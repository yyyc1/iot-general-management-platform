package org.springblade.iotdevice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springblade.iotdevice.entity.Device;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/8/7 12:26
 **/

@Mapper
public interface DeviceMapper extends BaseMapper<Device> {
}
