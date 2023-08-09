package org.springblade.iotdevice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springblade.iotdevice.entity.ScanMessage;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/7/27 16:54
 **/
@Mapper
public interface ScanMapper extends BaseMapper<ScanMessage> {
}
