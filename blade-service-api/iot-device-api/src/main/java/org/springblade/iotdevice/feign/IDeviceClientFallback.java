package org.springblade.iotdevice.feign;

import org.springblade.core.tool.api.R;
import org.springblade.iotdevice.entity.ScanMessage;
import org.springblade.iotdevice.feign.IDeviceClient;
import org.springframework.stereotype.Component;

@Component
public class IDeviceClientFallback implements IDeviceClient {
	@Override
	public R<ScanMessage> getScanMessage(Long deviceMessageId) {
		return R.fail("访问失败");
	}

	@Override
	public R<Boolean> insertScanMessage(ScanMessage scanMessage) {
		return R.fail("访问失败");
	}
}
