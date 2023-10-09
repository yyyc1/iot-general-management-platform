package org.springblade.iotdevice.constant;

import com.baomidou.mybatisplus.annotation.EnumValue;

public enum DeviceMessageTypeEnum {

	SCAN(1),
	SHOT(2),
	TRIGGER(3),
	MODE(4),
	PICK(5),
	HELLO(6);

	@EnumValue
	private int value;
	DeviceMessageTypeEnum(int i) {
		value = i;
	}
	public int getValue(){
		return value;
	}

}
