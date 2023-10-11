package org.springblade.iotdevice.service.impl;

import org.springblade.iotdevice.dto.MessageDTO;
import org.springblade.iotdevice.service.IRoboticArmMessageService;
import org.springframework.stereotype.Service;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023-10-11 14:32
 **/
@Service
public class RoboticArmMessageService implements IRoboticArmMessageService {
	@Override
	public MessageDTO getMessageByID(Long id) {
		return MessageDTO.getDefaultData();
	}
}
