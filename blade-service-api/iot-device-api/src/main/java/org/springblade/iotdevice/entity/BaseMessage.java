package org.springblade.iotdevice.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import org.springblade.iotdevice.constant.DeviceMessageTypeEnum;
import org.springblade.iotdevice.constant.DeviceMessageTypeHandler;

import java.util.Date;

import static com.baomidou.mybatisplus.annotation.IdType.AUTO;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/7/27 16:46
 *
 * 设备消息抽象类
 **/
@Setter
@Getter
@TableName("blade_device_message")
public abstract class BaseMessage {

	/**
	 * 信息主键id
	 */
	@TableId(type = AUTO,value = "id")
	private Long id;

	/**
	 * 设备ID
	 */
	@JSONField(name = "device_id")
	@TableField(value = "device_id")
	private Long deviceId;


	@TableField(value="message_type",typeHandler = DeviceMessageTypeHandler.class)
	@JSONField(name = "message_type")
	private DeviceMessageTypeEnum messageType;


	/**
	 * 上传时间
	 */
	@TableField(value = "time",fill = FieldFill.INSERT)
	private Date time;

}
