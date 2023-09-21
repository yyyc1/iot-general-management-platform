package org.springblade.gateway.tcp;

import io.netty.channel.Channel;
import io.netty.channel.socket.SocketChannel;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
public class NettyChannelMap {
	public Map<String, Channel> map = new ConcurrentHashMap<String, Channel>();

	public void add(String deviceId, Channel socketChannel) {
		map.put(deviceId, socketChannel);
	}

	public Channel get(String deviceId) {
		return map.get(deviceId);
	}

	// 从内存中移除SocketChannel
	public String removeValue(Channel removeChannel) {
		for (Map.Entry entry : map.entrySet()) {
			if (entry.getValue() == removeChannel) {
				map.remove(entry.getKey());
				log.info("服务端从内存中移除socketChannel对象:" + entry.getKey());
				return entry.getKey().toString();
			}
		}
		return null;
	}

	public String remove(String deviceId) {
		map.remove(deviceId);
		log.info("服务端从内存中移除socketChannel对象:" + deviceId);
		return deviceId;
	}
}
