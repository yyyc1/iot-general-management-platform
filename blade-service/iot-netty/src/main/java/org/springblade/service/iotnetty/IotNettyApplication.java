package org.springblade.service.iotnetty;

import org.springblade.common.constant.IOTAppConstant;
import org.springblade.core.cloud.client.BladeCloudApplication;
import org.springblade.core.launch.BladeApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@BladeCloudApplication
public class IotNettyApplication {
	public static void main(String[] args) {
		BladeApplication.run(IOTAppConstant.APPLICATION_NETTY,IotNettyApplication.class, args);
	}
}
