package org.springblade.iotdevice.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springblade.iotdevice.entity.Device;
import org.springblade.iotdevice.mapper.DeviceMapper;
import org.springblade.iotdevice.service.IDeviceService;
import org.springframework.stereotype.Service;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/8/7 12:27
 **/

@Service
public class DeviceService extends ServiceImpl<DeviceMapper, Device> implements IDeviceService {
}
