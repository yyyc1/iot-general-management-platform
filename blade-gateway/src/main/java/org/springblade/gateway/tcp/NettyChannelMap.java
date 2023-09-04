package org.springblade.gateway.tcp;

import io.netty.channel.socket.SocketChannel;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
public class NettyChannelMap {
	private static Map<String, SocketChannel> map = new ConcurrentHashMap<String, SocketChannel>();
	public static void add(String clientId, SocketChannel socketChannel) {
		map.put(clientId, socketChannel);
	}

	public static SocketChannel get(String clientId) {
		return map.get(clientId);
			}
			// 从内存中移除SocketChannel
			public static String removeValue(SocketChannel removeChannel) {
				for (Map.Entry entry : map.entrySet()) {
					if (entry.getValue() == removeChannel) {
						map.remove(entry.getKey());
						log.info("服务端从内存中移除socketChannel对象:" + entry.getKey());
				return entry.getKey().toString();
			}
		}
		return null;
	}
}
