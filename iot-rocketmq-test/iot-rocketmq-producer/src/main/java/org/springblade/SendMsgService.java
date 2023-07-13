package org.springblade;

import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SendMsgService {

	@Autowired
	private RocketMQTemplate rocketMQTemplate;

	public void sendMsg(String msg) throws Exception{
		rocketMQTemplate.convertAndSend("iot-test",msg);
	}
}
