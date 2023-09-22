package org.springblade.iotdevice.tcp;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.json.JsonObjectDecoder;

import java.util.List;

public class NettyJsonObjectDecoder extends JsonObjectDecoder {
	@Override
	protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out){
		try {
			super.decode(ctx,in,out);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
