package org.springblade.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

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
public abstract class Message {

	/**
	 * 信息主键id
	 */
	@TableId(type = AUTO,value = "id")
	private Long id;

	/**
	 * 设备ID
	 */
	@TableField(value = "device_id")
	private Long equipmentID;



	/**
	 * 设备图像URL
	 */
	@TableField(value = "url")
	private String url;

	/**
	 * 上传时间
	 */
	@TableField(value = "time",fill = FieldFill.INSERT)
	private Date time;

}
