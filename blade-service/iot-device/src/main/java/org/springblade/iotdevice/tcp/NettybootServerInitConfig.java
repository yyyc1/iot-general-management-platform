package org.springblade.iotdevice.tcp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NettybootServerInitConfig implements ApplicationListener<ApplicationReadyEvent> {
	@Autowired
    NettyServer nettyServer;

	@Override
	public void onApplicationEvent(ApplicationReadyEvent event) {
		nettyServer.start();
	}
}
