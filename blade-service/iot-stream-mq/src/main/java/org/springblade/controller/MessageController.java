package org.springblade.controller;

import lombok.extern.slf4j.Slf4j;
//import org.springblade.entity.ScanMessage;
//import org.springblade.mapper.ScanMapper;
import org.springblade.iotdevice.entity.ScanMessage;
import org.springblade.iotdevice.feign.IDeviceClient;
import org.springblade.stream.producer.DefaultSendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/7/27 20:15
 **/

@RestController
@RequestMapping("/message")
@Slf4j
public class MessageController {

	@Autowired
	private DefaultSendService service;

	private IDeviceClient client;

	@GetMapping("/default")
	public void sendMessage() {
		service.sendMessage(ScanMessage.defaultMessage());
	}

	@GetMapping("/insert")
	public void insertTest() {
		client.insertScanMessage(ScanMessage.defaultMessage());
	}
}
