package org.springblade.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
@TableName("blade_equipment")
public class ScanMessage extends Message{

	/**
	 * 信息
	 */
	//TODO 后续可以把消息改为泛型

	@TableField(value = "information")
	private String information;


	public static ScanMessage defaultMessage() {
		ScanMessage message = new ScanMessage();
		message.setInformation("读码信息");
		message.setUrl("www.picture.com");
		message.setEquipmentName("扫码器");
		message.setEquipmentID(123456L);
		message.setTime(new Date());
		return message;
	}
}
