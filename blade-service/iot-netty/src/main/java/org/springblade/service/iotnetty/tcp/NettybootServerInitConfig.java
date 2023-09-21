package org.springblade.service.iotnetty.tcp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;
@Configuration
public class NettybootServerInitConfig implements ApplicationListener<ApplicationReadyEvent> {
	@Autowired
    NettyServer nettyServer;

	@Override
	public void onApplicationEvent(ApplicationReadyEvent event) {
		nettyServer.start();
	}
}
