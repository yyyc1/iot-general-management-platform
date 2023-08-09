package org.springblade.iotdevice.constant;

import com.baomidou.mybatisplus.annotation.EnumValue;

public enum DeviceMessageTypeEnum {

	SCAN(1);
	@EnumValue
	private int value;
	DeviceMessageTypeEnum(int i) {
		value = i;
	}
	public int getValue(){
		return value;
	}

}
