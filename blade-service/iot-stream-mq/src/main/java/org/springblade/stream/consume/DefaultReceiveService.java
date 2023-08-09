package org.springblade.stream.consume;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;

import org.springblade.iotdevice.entity.ScanMessage;
import org.springblade.iotdevice.feign.IDeviceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


/**
 * @author HDU-AIOT-WuHD
 * @date 2023/7/27 16:59
 *
 * 使用默认通道消费消息
 **/
@Slf4j
@Component
@RocketMQMessageListener(consumerGroup = "iot-rocketmq",topic = "iot-test")
public class DefaultReceiveService implements RocketMQListener<String> {
//
//	@Autowired
//	private ScanMapper scanMapper;
	@Qualifier("org.springblade.iotdevice.feign.IDeviceClient")
	@Autowired
	IDeviceClient deviceClient;
	@Override
	public void onMessage(String message) {
		ScanMessage scanMessage = JSON.parseObject(message, ScanMessage.class);
		deviceClient.insertScanMessage(scanMessage);
//
//		log.info("接收到消息[{}]",JSON.toJSONString(scanMessage));
//		//todo:operation switch
//
//		scanMapper.insert(scanMessage);

	}
}
