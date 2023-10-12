package org.springblade.iotdevice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023-10-12 14:06
 **/

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoboticArmChangeMode {

	private Long deviceId;

	private Integer modeType;

}
