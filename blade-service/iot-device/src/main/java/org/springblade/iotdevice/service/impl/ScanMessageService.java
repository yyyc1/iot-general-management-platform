package org.springblade.iotdevice.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.NotImplementedException;
import org.springblade.iotdevice.entity.ScanMessage;
import org.springblade.iotdevice.mapper.ScanMapper;
import org.springblade.iotdevice.service.IScanMessageService;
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


	@Override
	public boolean insertMessage(ScanMessage scanMessage) {
		if(scanMapper.insert(scanMessage)==1){
			return true;
		}
		return false;
	}

	@Override
	public boolean sendMessage(ScanMessage scanMessage) {
		throw new NotImplementedException();
	}
}
