package org.springblade;

import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springblade.entity.TemperatureDemo;
import org.springframework.stereotype.Component;

@Component
@RocketMQMessageListener(consumerGroup = "iot-rocketmq",topic = "iot-test")
public class ConsumerListener implements RocketMQListener<TemperatureDemo> {


	@Override
	public void onMessage(TemperatureDemo temperatureDemo) {
		System.out.println(temperatureDemo.toString());
	}
}
