package org.springblade.iotdevice.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

import static com.baomidou.mybatisplus.annotation.IdType.AUTO;

@Setter
@Getter
@TableName("blade_device_robotic_arm_message")
public class RoboticArmMessage {
	/**
	 * 主键id
	 */
	@TableId(type = AUTO,value = "id")
	private Long id;
	/**
	 *设备ID
	 */
	@TableField(value = "device_id")
	private Long deviceId;
	/**
	 * 租户id
	 */
	@TableField(value = "tenant_id")
	private Integer tenantId;

	@TableField(value = "processed_img_url")
	private String processedImgURL;
	@TableField(value="object_num")
	private Integer objectNum;
	@TableField(value="created_at")
	private Date createdAt;
	@TableField(value="message_type")
	private Integer messageType;
	@TableField(value="mode_type")
	private Integer modeType;
	@TableField(value = "pick_index")
	private Integer pickIndex;
}
