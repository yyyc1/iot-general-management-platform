package org.springblade.iotdevice.service;

import org.springblade.iotdevice.dto.MessageDTO;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023-10-11 14:31
 **/
public interface IRoboticArmMessageService {

	MessageDTO getMessageByID(Long id);
}
