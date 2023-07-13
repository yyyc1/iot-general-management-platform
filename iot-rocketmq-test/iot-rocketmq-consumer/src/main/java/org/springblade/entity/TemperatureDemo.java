package org.springblade.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 温度传感器相关信息
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TemperatureDemo {

	/**
	 * 设备ID
	 */
	private Long id;

	/**
	 * 温度
	 */
	private Float temperature;

	/**
	 * 时间
	 */
	private Date time;
}
