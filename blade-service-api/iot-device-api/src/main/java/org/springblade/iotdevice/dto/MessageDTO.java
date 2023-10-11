package org.springblade.iotdevice.dto;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import org.springblade.iotdevice.constant.DeviceMessageTypeEnum;
import org.springblade.iotdevice.constant.DeviceTypeEnum;
import org.springblade.iotdevice.entity.BaseMessage;

@Data
public class MessageDTO extends BaseMessage {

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


	public static MessageDTO getDefaultData() {
		MessageDTO messageDTO = new MessageDTO();
		messageDTO.setId(1L);
		messageDTO.setUrl("http://10.131.131.131:1312/pic/2022/09/27/21/HangZhou_ZA_1134567891205_20220927213726691_BBBB_Top_00001901_GR_01_CCCCCC.jpg");
		messageDTO.setNumber(3);
		messageDTO.setMessageType(DeviceMessageTypeEnum.MODE);
		messageDTO.setDeviceId(10L);
		messageDTO.setModeType(1);
		return messageDTO;
	}
}
