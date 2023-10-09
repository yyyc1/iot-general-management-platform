package org.springblade.gateway.mqservice;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class DeviceSendService {
	@Autowired
	private RocketMQTemplate rocketMQTemplate;


	public void sendMessage(String message) {
		rocketMQTemplate.convertAndSend("iot-test",message);
		log.info("在 DeviceSendService 中发送消息 [{}]",message);
	}
}
  
