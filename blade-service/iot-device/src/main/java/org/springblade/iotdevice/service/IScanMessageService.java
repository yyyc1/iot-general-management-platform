package org.springblade.iotdevice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.springblade.iotdevice.entity.ScanMessage;;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/7/27 16:55
 **/
public interface IScanMessageService extends IService<ScanMessage> {

	boolean insertMessage(ScanMessage scanMessage);

	boolean sendMessage(ScanMessage scanMessage);
}
