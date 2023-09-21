package org.springblade.gateway.tcp;

import com.fasterxml.jackson.core.io.JsonStringEncoder;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;
import io.netty.handler.codec.LineBasedFrameDecoder;
import io.netty.handler.codec.bytes.ByteArrayDecoder;
import io.netty.handler.codec.bytes.ByteArrayEncoder;
import io.netty.handler.codec.json.JsonObjectDecoder;
import io.netty.handler.codec.string.LineEncoder;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class NettyServer {
	@Value("${rocketmq.port}")
	private int port;
	@Autowired
	private NettyServerHandler nettyServerHandler;
	public NettyServer() {
	}
	public void start() {
		// 负责连接请求
		EventLoopGroup bossGroup = new NioEventLoopGroup();
		// 负责事件响应
		EventLoopGroup workerGroup = new NioEventLoopGroup();
		try {
			// 服务器启动项
			ServerBootstrap serverBootstrap = new ServerBootstrap();
			// 临时存放已完成三次握手的请求的队列的最大长度。
			// 如果未设置或所设置的值小于1，Java将使用默认值50。
			// 如果大于队列的最大长度，请求会被拒绝
			serverBootstrap.option(ChannelOption.SO_BACKLOG, 1024);
			// 保持长连接状态
			serverBootstrap.childOption(ChannelOption.SO_KEEPALIVE, true);
			//绑定线程池：handler是针对bossGroup，childHandler是针对workerHandler
			serverBootstrap.group(bossGroup, workerGroup)
				// 选择nioChannel
				.channel(NioServerSocketChannel.class)
				// 绑定监听端口
				.localAddress(this.port)
				// 绑定客户端连接时候触发操作
				.childHandler(new ChannelInitializer<SocketChannel>() {
					@Override
					protected void initChannel(SocketChannel ch) throws Exception {
						//System.out.println("新增客户端连接，IP：" + ch.localAddress().getHostName() + "，Port:" + ch.localAddress().getPort());
						//ch.pipeline().addLast(new LengthFieldBasedFrameDecoder(1024, 22, 2, 1, 0));
						ch.pipeline().addLast(new JsonObjectDecoder());
						ch.pipeline().addLast(new LineEncoder());// 编码（发送数据）
						ch.pipeline().addLast(nettyServerHandler); // 客户端触发操作
					}
				});

			// 服务器异步创建绑定定
			ChannelFuture channelFuture = serverBootstrap.bind().sync();
			//该方法进行阻塞,等待服务端链路关闭之后继续执行。
			//这种模式一般都是使用Netty模块主动向服务端发送请求，然后最后结束才使用
			channelFuture.channel().closeFuture().sync();
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			// 释放线程池资源
			bossGroup.shutdownGracefully();
			workerGroup.shutdownGracefully();
		}
	}
}
