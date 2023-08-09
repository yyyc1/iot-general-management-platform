package org.springblade.iotdevice.feign;

import com.sun.org.apache.xpath.internal.operations.Bool;
import org.springblade.common.constant.IOTAppConstant;

import org.springblade.core.tool.api.R;
import org.springblade.iotdevice.entity.ScanMessage;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
	value = IOTAppConstant.APPLICATION_DEVICE,
	fallback = IDeviceClientFallback.class
)
public interface IDeviceClient {
	String API_PREFIX = "/device";
	@GetMapping(API_PREFIX + "/getScanMessage")
	R<ScanMessage> getScanMessage(@RequestParam("deviceMessageId") Long deviceMessageId);
	@PostMapping(API_PREFIX+"/insertScanMessage")
	R<Boolean> insertScanMessage(@RequestBody ScanMessage scanMessage);
}
