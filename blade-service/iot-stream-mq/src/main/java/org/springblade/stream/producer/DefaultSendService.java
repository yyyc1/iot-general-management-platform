package org.springblade.stream.producer;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
//import org.springblade.entity.ScanMessage;
import org.springblade.iotdevice.entity.ScanMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/7/27 16:58
 *
 * 使用默认消息通道发送消息
 **/
@Slf4j
@Service
public class DefaultSendService {

	@Autowired
	private RocketMQTemplate rocketMQTemplate;


	public void sendMessage(ScanMessage message) {

		String msg = JSON.toJSONString(message);

		rocketMQTemplate.convertAndSend("iot-test",msg);
		log.info("在 DefaultSendService 中发送消息 [{}]",msg);
	}
}
