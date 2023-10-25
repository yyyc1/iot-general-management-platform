package org.springblade.stream.consume;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;

import org.springblade.iotdevice.dto.MessageDTO;
import org.springblade.iotdevice.entity.ScanMessage;
import org.springblade.iotdevice.feign.IDeviceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;
/**
 * @author HDU-AIOT-WuHD
 * @date 2023/7/27 16:59
 *
 * 使用默认通道消费消息
 **/
@Slf4j
@Component
@RocketMQMessageListener(consumerGroup = "iot-rocketmq",topic = "iot-test",selectorExpression = "ARM||CAM")
public class DeviceReceiveService implements RocketMQListener<String> {
//
//	@Autowired
//	private ScanMapper scanMapper;
	@Qualifier("org.springblade.iotdevice.feign.IDeviceClient")
	@Autowired
	IDeviceClient deviceClient;
//	@Override
//	public void onMessage(String message) {
//		Message mqMessage = new Message();
//		ScanMessage scanMessage = JSON.parseObject(message, ScanMessage.class);
//		System.out.println(message);
//		deviceClient.insertScanMessage(scanMessage);
////
////		log.info("接收到消息[{}]",JSON.toJSONString(scanMessage));
////		//todo:operation switch
////
////		scanMapper.insert(scanMessage);
//
//	}

	@Override
	public void onMessage(String message) {
		System.out.println(message);
		MessageDTO messageDTO=null;
		try {
			messageDTO = JSON.parseObject(message, MessageDTO.class);
		}
		catch (Exception e){
			log.info("messageDTO转换失败");
			e.printStackTrace();
		}
		switch (messageDTO.getDeviceType()){
			case ARM:
				break;
			case CAM:
				ScanMessage scanMessage = JSON.parseObject(message, ScanMessage.class);
				deviceClient.insertScanMessage(scanMessage);
				break;
			default:

		}
	}
}
