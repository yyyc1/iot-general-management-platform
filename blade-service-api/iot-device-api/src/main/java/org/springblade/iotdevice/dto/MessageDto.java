package org.springblade.iotdevice.dto;

import lombok.Data;
import org.springblade.iotdevice.constant.DeviceMessageTypeEnum;
import org.springblade.iotdevice.constant.DeviceTypeEnum;
import org.springblade.iotdevice.entity.BaseMessage;
import org.springblade.iotdevice.entity.ScanMessage;

@Data
public class MessageDto extends BaseMessage {
	private DeviceTypeEnum deviceType;
	private DeviceMessageTypeEnum messageType;
	//0 for auto 1 for manual
	private Integer modeType;
	private String url;
	private Integer number;
	private double[][] coordinates;
}
