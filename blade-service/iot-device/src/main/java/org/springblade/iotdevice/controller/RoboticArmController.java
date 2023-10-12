package org.springblade.iotdevice.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.springblade.core.tool.api.R;
import org.springblade.iotdevice.dto.MessageDTO;
import org.springblade.iotdevice.dto.RoboticArmChangeMode;
import org.springblade.iotdevice.dto.RoboticArmGrabGood;
import org.springblade.iotdevice.service.IRoboticArmMessageService;
import org.springblade.iotdevice.service.impl.RoboticArmMessageService;
import org.springblade.iotdevice.tcp.NettyServerHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;
import java.util.Map;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023-10-11 14:28
 **/
@RestController
@RequestMapping("/robotic-arm")
public class RoboticArmController {


	@Autowired
	private NettyServerHandler nettyServerHandler;

	@Autowired
	private IRoboticArmMessageService roboticArmMessageService;

	@GetMapping("/getMessageById")
	public R getNettyMessage(@NotNull @RequestParam Long messageId) {
		return R.data(roboticArmMessageService.getMessageByID(messageId));
	}

	@PostMapping("/sendNettyMessage")
	public R<String> sendNettyMessage(@RequestBody MessageDTO message){
		if(message.getDeviceId()==null) return R.data("No deviceId");
		nettyServerHandler.send(message);
		return R.data("OK");
	}


	@PostMapping("/changeMode")
	public R changeMode(@NotNull @RequestBody RoboticArmChangeMode mode) {

		System.out.println(mode.toString());
		return R.data("OK");
	}


	@PostMapping("/grab-good")
	public R grabGood(@NotNull @RequestBody RoboticArmGrabGood grabGood) {
		System.out.println(grabGood.toString());
		return R.data("ok");
	}
}
