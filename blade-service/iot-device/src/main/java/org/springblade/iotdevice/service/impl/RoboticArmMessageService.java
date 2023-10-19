package org.springblade.iotdevice.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.modelmapper.ModelMapper;
import org.springblade.core.mp.support.Condition;
import org.springblade.iotdevice.dto.MessageDTO;
import org.springblade.iotdevice.dto.RoboticArmChangeMode;
import org.springblade.iotdevice.dto.RoboticArmGrabGood;
import org.springblade.iotdevice.entity.RoboticArmMessage;
import org.springblade.iotdevice.mapper.RoboticArmMessageMapper;
import org.springblade.iotdevice.service.IRoboticArmMessageService;
import org.springblade.iotdevice.tcp.NettyServerHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.sql.Wrapper;


/**
 * @author HDU-AIOT-WuHD
 * @date 2023-10-11 14:32
 **/
@Service
public class RoboticArmMessageService extends ServiceImpl<RoboticArmMessageMapper, RoboticArmMessage> implements IRoboticArmMessageService {

	@Autowired
	private RoboticArmMessageMapper roboticArmMessageMapper;
	@Autowired
	private NettyServerHandler nettyServerHandler;
	@Autowired
	@Qualifier("deviceModelMapper")
	ModelMapper modelMapper;
	@Override
	public MessageDTO getMessageByID(Long id) {

		RoboticArmMessage message=new RoboticArmMessage();
		message.setId(id);
		message = roboticArmMessageMapper.selectOne(Condition.getQueryWrapper(message));
		MessageDTO messageDTO = modelMapper.map(message,MessageDTO.class);
		return messageDTO;


	}
	public MessageDTO getLatestShotMessageByDeviceId(Long deviceId){
		RoboticArmMessage message=new RoboticArmMessage();
		message.setDeviceId(deviceId);
		message = roboticArmMessageMapper.selectOne(Condition.getQueryWrapper(message).orderByDesc("created_at").last("limit 1"));
		MessageDTO messageDTO = modelMapper.map(message,MessageDTO.class);
		return messageDTO;
	}
	@Override
	public void changeMode(RoboticArmChangeMode changeMode) {

	}

	@Override
	public void grabGood(RoboticArmGrabGood grabGood) {

	}


}
