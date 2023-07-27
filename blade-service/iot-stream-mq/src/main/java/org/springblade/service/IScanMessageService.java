package org.springblade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.springblade.entity.ScanMessage;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/7/27 16:55
 **/
public interface IScanMessageService extends IService<ScanMessage> {

	void insertMessage(ScanMessage scanMessage);

	void sendMessage(ScanMessage scanMessage);
}
