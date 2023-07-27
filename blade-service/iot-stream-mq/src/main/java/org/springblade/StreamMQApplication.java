package org.springblade;

import org.springblade.core.launch.BladeApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.cloud.client.SpringCloudApplication;

@SpringCloudApplication
public class StreamMQApplication {

	public static void main(String[] args) {
		BladeApplication.run("stream-mq", StreamMQApplication.class,args);
	}
}
