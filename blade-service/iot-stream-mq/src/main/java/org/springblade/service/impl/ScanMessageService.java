package org.springblade.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springblade.entity.ScanMessage;
import org.springblade.mapper.ScanMapper;
import org.springblade.service.IScanMessageService;
import org.springblade.stream.producer.DefaultSendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/7/27 21:19
 **/
@Service
public class ScanMessageService extends ServiceImpl<ScanMapper, ScanMessage> implements IScanMessageService {

	@Autowired
	private ScanMapper scanMapper;

	@Autowired
	private DefaultSendService service;

	@Override
	public void insertMessage(ScanMessage scanMessage) {

	}

	@Override
	public void sendMessage(ScanMessage scanMessage) {
		service.sendMessage(scanMessage);
	}
}
