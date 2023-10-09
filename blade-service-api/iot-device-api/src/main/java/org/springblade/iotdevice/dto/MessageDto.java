package org.springblade.iotdevice.dto;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springblade.iotdevice.constant.DeviceMessageTypeEnum;
import org.springblade.iotdevice.constant.DeviceTypeEnum;
import org.springblade.iotdevice.entity.BaseMessage;
import org.springblade.iotdevice.entity.ScanMessage;

@Data
public class MessageDto extends BaseMessage {
	@JSONField(name = "device_type")
	private DeviceTypeEnum deviceType;
	@JSONField(name = "msg_type")
	private DeviceMessageTypeEnum msgType;
	//0 for auto 1 for manual
	@JSONField(name = "mode_type")
	private Integer modeType;
	private String url;
	private Integer number;
	private double[][] coordinates;
	private Integer index;
}
