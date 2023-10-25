package org.springblade.iotdevice.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.modelmapper.ModelMapper;
import org.springblade.core.tool.api.R;
import org.springblade.iotdevice.constant.DeviceMessageTypeEnum;
import org.springblade.iotdevice.constant.DeviceTypeEnum;
import org.springblade.iotdevice.dto.MessageDTO;
import org.springblade.iotdevice.dto.RoboticArmChangeMode;
import org.springblade.iotdevice.dto.RoboticArmGrabGood;
import org.springblade.iotdevice.entity.RoboticArmMessage;
import org.springblade.iotdevice.service.IRoboticArmMessageService;
import org.springblade.iotdevice.service.impl.RoboticArmMessageService;
import org.springblade.iotdevice.tcp.NettyServerHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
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
	@Qualifier("deviceModelMapper")
	ModelMapper deviceModelMapper;
	@Autowired
	private NettyServerHandler nettyServerHandler;

	@Autowired
	private IRoboticArmMessageService roboticArmMessageService;
	@PostMapping("/insertMessage")
	public R insertMessage(@NotNull @RequestBody MessageDTO message) {
		RoboticArmMessage roboticArmMessage=deviceModelMapper.map(message,RoboticArmMessage.class);
		return R.data(new Boolean(roboticArmMessageService.save(roboticArmMessage)));
	}
	@GetMapping("/getMessageById")
	public R getMessageById(@NotNull @RequestParam Long messageId) {
		return R.data(roboticArmMessageService.getMessageByID(messageId));
	}
	@GetMapping("/getLatestShotMessageByDeviceId")
	public R getLatestShotMessageByDeviceId(@NotNull @RequestParam Long messageId) {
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
		MessageDTO messageDTO =new MessageDTO();
		messageDTO.setDeviceId(mode.getDeviceId());
		messageDTO.setDeviceType(DeviceTypeEnum.ARM);
		messageDTO.setMessageType(DeviceMessageTypeEnum.MODE);
		messageDTO.setModeType(mode.getModeType());
		if (mode.getModeType()==1){
			sendNettyMessage(messageDTO);
			messageDTO.setMsgType(DeviceMessageTypeEnum.TRIGGER);
			return sendNettyMessage(messageDTO);
		}
		return sendNettyMessage(messageDTO);
	}


	@PostMapping("/grab-good")
	public R grabGood(@NotNull @RequestBody RoboticArmGrabGood grabGood) {
		MessageDTO messageDTO =new MessageDTO();
		messageDTO.setDeviceId(grabGood.getDeviceId());
		messageDTO.setDeviceType(DeviceTypeEnum.ARM);
		messageDTO.setMessageType(DeviceMessageTypeEnum.PICK);
		messageDTO.setIndex(grabGood.getIndex());
		//System.out.println(grabGood.toString());
		return sendNettyMessage(messageDTO);
	}
	@PostMapping("/test")
	public R test() {
		//roboticArmMessageService.getLatestShotMessageByDeviceId(10L);
		return R.data(roboticArmMessageService.getMessageByID(1L));
	}
}
