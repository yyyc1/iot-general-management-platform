package org.springblade.iotdevice.controller;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import net.bytebuddy.implementation.bind.annotation.Default;
import org.apache.commons.lang3.NotImplementedException;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.tool.api.R;
import org.springblade.iotdevice.dto.MessageDto;
import org.springblade.iotdevice.entity.ScanMessage;
import org.springblade.iotdevice.service.IScanMessageService;
import org.springblade.iotdevice.tcp.NettyServerHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Nullable;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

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
	@Autowired
	private NettyServerHandler nettyServerHandler;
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
	@ApiOperation(value="获取设备扫描信息",notes="deviceMessageId")
	public R getScanMessage(@NotNull @RequestParam Long deviceMessageId){
		return R.data(scanMessageService.getById(deviceMessageId));
	}
	@GetMapping("/getScanMessageByDeviceID")
	@ApiOperationSupport(order=3)
	@ApiOperation(value="获取设备扫描信息",notes="需要传入deviceID, startIndex,count")
	public R<List<ScanMessage>> getScanMessageByDeviceID(@NotNull @RequestParam Long deviceID,
														 @RequestParam(required = false, defaultValue = "0") Long startIndex,
														 @RequestParam(required = false, defaultValue = "10") Integer count){
		ScanMessage message=new ScanMessage();
		message.setDeviceId(deviceID);
		return R.data(scanMessageService.list(Condition.getQueryWrapper(message).last("limit "+startIndex+","+count)));
	}
 	@PostMapping("/sendNettyMessage")
	public R<String> sendNettyMessage(@RequestBody MessageDto message){
		if(message.getDeviceId()==null) return R.data("No deviceId");
		nettyServerHandler.send(message);
		return R.data("OK");
	}

}
