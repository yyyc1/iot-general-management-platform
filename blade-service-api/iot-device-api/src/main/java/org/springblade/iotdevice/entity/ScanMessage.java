package org.springblade.iotdevice.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springblade.iotdevice.constant.DeviceMessageTypeEnum;
import org.springblade.iotdevice.constant.DeviceTypeEnum;

import java.util.Date;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/7/27 16:48
 *
 * 扫码设备信息
 *
 **/


@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("blade_device_message")
public class ScanMessage extends Message{

	/**
	 * 信息
	 */
	//TODO 后续可以把消息改为泛型

	@TableField(value = "information")
	private String information;
	/**
	 * 设备图像URL
	 */
	@TableField(value = "url")
	private String url;
	public static ScanMessage defaultMessage() {
		ScanMessage message = new ScanMessage();
		message.setInformation("读码信息");
		message.setUrl("https://www.picture.com");
		message.setDeviceId(123456L);
		message.setTime(new Date());
		message.setMessageType(DeviceMessageTypeEnum.SCAN);
		return message;
	}
}
