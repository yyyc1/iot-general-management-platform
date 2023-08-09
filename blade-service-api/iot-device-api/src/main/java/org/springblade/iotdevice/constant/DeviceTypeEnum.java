package org.springblade.iotdevice.constant;

import com.baomidou.mybatisplus.annotation.EnumValue;

public enum DeviceTypeEnum {
	CAM(1),
	ARM(2);

	private int value;
	DeviceTypeEnum(int i) {
		this.value=i;
	}

	public int getValue() {
		return value;
	}
}
