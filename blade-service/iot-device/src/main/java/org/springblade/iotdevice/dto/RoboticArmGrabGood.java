package org.springblade.iotdevice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023-10-12 15:24
 **/

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoboticArmGrabGood {

	private Long deviceId;
	private Integer index;
}
