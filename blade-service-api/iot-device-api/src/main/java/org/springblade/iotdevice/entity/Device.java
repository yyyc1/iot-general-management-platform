package org.springblade.iotdevice.entity;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/8/7 12:19
 **/

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import static com.baomidou.mybatisplus.annotation.IdType.AUTO;

/**
 * 设备
 */

@Setter
@Getter
@TableName("blade_device")
public class Device {

	/**
	 * 主键id
	 */
	@TableId(type = AUTO,value = "id")
	private Integer id;
	/**
	 *设备名称
	 */
	@TableField(value = "device_name")
	private String name;
	/**
	 * 租户id
	 */
	@TableField(value = "tenant_id")
	private Integer tenantId;
	/**
	 * 设备类型
	 * 1：扫码器
	 * 后续会添加
	 */
	@TableField(value = "device_type")
	private Integer type;
}
