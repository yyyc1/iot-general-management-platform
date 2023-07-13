package org.springblade.controller;


import org.springblade.SendMsgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/iot-test")
public class ProducerController {

	@Autowired
	private SendMsgService sendMsgService;

	@PostMapping("/producer")
	public String sendMsg(@RequestParam String msg) throws Exception {
		sendMsgService.sendMsg(msg);
		return "msg";
	}
}
