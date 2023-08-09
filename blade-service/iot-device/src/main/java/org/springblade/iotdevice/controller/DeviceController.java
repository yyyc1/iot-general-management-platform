package org.springblade.iotdevice.controller;

import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.apache.commons.lang3.NotImplementedException;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.tool.api.R;
import org.springblade.iotdevice.entity.ScanMessage;
import org.springblade.iotdevice.service.IScanMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.Date;

@RestController
@RequestMapping("/device")
@AllArgsConstructor
public class DeviceController {
	@Autowired
	private IScanMessageService scanMessageService;
//	@ApiOperationSupport(order = 1)
//	@ApiOperation(value = "查看详情", notes = "传入id")
//	@GetMapping("/detail")
//	public R<UserVO> detail(User user) {
//		User detail = userService.getOne(Condition.getQueryWrapper(user));
//		return R.data(UserWrapper.build().entityVO(detail));
//	}
	@PostMapping("/insertScanMessage")
	@ApiOperationSupport(order = 1)
	@ApiOperation(value = "新增", notes = "传入message")
	public R insertScanMessage(@Valid @RequestBody ScanMessage message) {
		message.setTime(new Date());
		return R.data(scanMessageService.insertMessage(message));
		//return R.status(userService.submit(user));
	}
	@GetMapping("/test")
	public R test(){
		return R.data("成功");
	}
	@GetMapping("/getScanMessage")
	@ApiOperationSupport(order=2)
	@ApiOperation(value="获取设备扫描信息",notes="需要传入device_message_id")
	public R getScanMessage(@NotNull @RequestParam Long deviceMessageId){
		return R.data(scanMessageService.getById(deviceMessageId));
	}

}
