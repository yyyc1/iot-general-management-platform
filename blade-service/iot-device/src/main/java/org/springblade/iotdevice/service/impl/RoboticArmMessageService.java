package org.springblade.iotdevice.service.impl;

import com.alibaba.fastjson.JSON;
import org.springblade.iotdevice.dto.MessageDTO;
import org.springblade.iotdevice.dto.RoboticArmChangeMode;
import org.springblade.iotdevice.dto.RoboticArmGrabGood;
import org.springblade.iotdevice.service.IRoboticArmMessageService;
import org.springblade.iotdevice.tcp.NettyServerHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023-10-11 14:32
 **/
@Service
public class RoboticArmMessageService implements IRoboticArmMessageService {


	@Autowired
	private NettyServerHandler nettyServerHandler;

	@Override
	public MessageDTO getMessageByID(Long id) {
		return MessageDTO.getDefaultData();
	}

	@Override
	public void changeMode(RoboticArmChangeMode changeMode) {

	}

	@Override
	public void grabGood(RoboticArmGrabGood grabGood) {

	}


}
