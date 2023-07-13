package org.springblade;

import org.apache.rocketmq.acl.common.SessionCredentials;
import org.apache.rocketmq.client.impl.factory.MQClientInstance;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springblade.entity.TemperatureDemo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Date;

@SpringBootTest
@RunWith(SpringRunner.class)
public class ConsumerApplicationTest {

	@Autowired
	private RocketMQTemplate rocketMQTemplate;

	@Test
	public void sendMsg() throws Exception{

		TemperatureDemo temperatureDemo = new TemperatureDemo();
		temperatureDemo.setId(10L);
		temperatureDemo.setTemperature(37.5F);
		temperatureDemo.setTime(new Date());

		String accessKey = "your_access_key";
		String secretKey = "your_secret_key";

		rocketMQTemplate.convertAndSend("iot-test",temperatureDemo);

	}
}
