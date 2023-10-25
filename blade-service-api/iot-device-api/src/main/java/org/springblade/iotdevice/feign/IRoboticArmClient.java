package org.springblade.iotdevice.feign;

import org.springblade.common.constant.IOTAppConstant;
import org.springblade.core.tool.api.R;
import org.springblade.iotdevice.entity.RoboticArmMessage;
import org.springblade.iotdevice.entity.ScanMessage;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
	value = IOTAppConstant.APPLICATION_DEVICE,
	fallback = IDeviceClientFallback.class
)
public interface IRoboticArmClient {
	String API_PREFIX = "/robotic-arm";
	@PostMapping(API_PREFIX+"/insertMessage")
	R<Boolean> getScanMessage(@RequestBody RoboticArmMessage roboticArmMessage);
}
