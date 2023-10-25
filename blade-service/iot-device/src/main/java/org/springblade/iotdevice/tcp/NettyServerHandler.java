package org.springblade.iotdevice.tcp;

import com.alibaba.fastjson.JSON;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.*;
import io.netty.util.CharsetUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springblade.iotdevice.dto.MessageDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
@ChannelHandler.Sharable
public class NettyServerHandler extends SimpleChannelInboundHandler {

	private NettyChannelMap nettyChannelMap;
	//region 使用依赖注入

	@Autowired
	private RocketMQTemplate rocketMQTemplate;

	public NettyServerHandler() {
	}

	@PostConstruct
	public void init() {
		nettyChannelMap = new NettyChannelMap();
	}
	//region

	/**
	 * channel 通道 action 活跃
	 * 当客户端主动链接服务端的链接后，这个通道就是活跃的了。也就是客户端与服务端建立了通信通道并且可以传输数据
	 */
	@Override
	public void channelActive(ChannelHandlerContext ctx) throws Exception {
		log.info("客户端连接成功：" + ctx.channel().localAddress().toString() + " 通道已激活！");
		ctx.writeAndFlush(ctx.alloc().buffer().writeBytes(("{\"welcome\":\"hello world\"}\n").getBytes()));
	}

	/**
	 * channel 通道 action 不活跃
	 * 当客户端主动断开服务端的链接后，这个通道就是不活跃的。也就是说客户端与服务端的关闭了通信通道并且不可以传输数据
	 */
	@Override
	public void channelInactive(ChannelHandlerContext ctx) throws Exception {
		log.info("客户端断开连接：" + ctx.channel().localAddress().toString() + " 通道不活跃！");
		// channel失效，从Map中移除
		nettyChannelMap.removeValue(ctx.channel());
		// 关闭流
		ctx.channel().disconnect();
		ctx.disconnect();

	}


	@Override
	protected void channelRead0(ChannelHandlerContext ctx, Object msg) throws Exception {
		log.info("服务器:收到客户端数据" + msg);
		try {
			// 在这里读取和处理消息的逻辑
			//ByteBuf byteBuf = (ByteBuf) msg;
			ByteBuf byteBuf = Unpooled.copiedBuffer((String)msg, CharsetUtil.UTF_8);
			byte[] data = new byte[byteBuf.readableBytes()];
			byteBuf.readBytes(data);
			String message = new String(data, StandardCharsets.UTF_8);
			MessageDTO messageDto = JSON.parseObject(message, MessageDTO.class);
			System.out.println("接收到消息：" + message + "\n");

			if (messageDto.getDeviceId() == null) {
				ctx.writeAndFlush(ctx.alloc().buffer().writeBytes(("{\"error\":\"no device_id\"}\n").getBytes()));
				return;
			}

			if (nettyChannelMap.get(messageDto.getDeviceId().toString()) == null) {
				nettyChannelMap.add(messageDto.getDeviceId().toString(), ctx.channel());
			}
			rocketMQTemplate.convertAndSend("iot-test".concat(":").concat(messageDto.getDeviceType().name()),JSON.toJSON(messageDto));
			//Date date = new Date();
			//处理完消息后，可以将结果发送回客户端
			//ctx.writeAndFlush(ctx.alloc().buffer().writeBytes(("测试返回"+date.toString()).getBytes()));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	/**
	 * 服务端发生异常的操作：可以做一些相应的处理，比如打印日志、关闭链接
	 */
	@Override
	public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
		log.error("服务端:发生异常，异常信息：" + cause.getMessage());
	}

	public void send(MessageDTO message) {
		Channel channel = nettyChannelMap.get(message.getDeviceId().toString());
		if (channel == null) {
			return;
		}
		channel.writeAndFlush(JSON.toJSONString(message).toLowerCase());
	}

	@Override
	protected void finalize() throws Throwable {
		try {
			// 输出销毁信息
			System.out.println("MyClass object is being destroyed.");
		} finally {
			super.finalize();
		}
	}
}
