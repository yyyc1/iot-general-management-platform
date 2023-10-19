package org.springblade.iotdevice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.springblade.iotdevice.dto.MessageDTO;
import org.springblade.iotdevice.dto.RoboticArmChangeMode;
import org.springblade.iotdevice.dto.RoboticArmGrabGood;
import org.springblade.iotdevice.entity.RoboticArmMessage;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023-10-11 14:31
 **/
public interface IRoboticArmMessageService extends IService<RoboticArmMessage> {

	MessageDTO getMessageByID(Long id);
	MessageDTO getLatestShotMessageByDeviceId(Long deviceId);
	void changeMode(RoboticArmChangeMode changeMode);

	void grabGood(RoboticArmGrabGood grabGood);
}
