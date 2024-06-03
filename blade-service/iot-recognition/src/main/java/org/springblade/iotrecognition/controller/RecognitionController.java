package org.springblade.iotrecognition.controller;

import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import mvpapitool.MvpBcApi;
import org.springblade.core.tool.api.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springblade.iotrecognition.entity.Picture;
import org.springblade.iotrecognition.service.IPicService;
import resulttool.BcResult;
import toolinterface.ToolInterface;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@RestController
@RequestMapping("/recognition")
@AllArgsConstructor
public class RecognitionController {

	private IPicService picService;

	@GetMapping("/test")
	public R test(){
		return R.data("成功");
	}

	@PostMapping("/upload")
	public R upload(@RequestParam("file") MultipartFile file) {
		Picture picture = new Picture();
		String filePath = "D:/iot-saber/public/img/pic/" + file.getOriginalFilename();

		if (file.isEmpty()) {
			return R.data("失败");
		}
		try {
			// 保存文件到指定位置
			picture.setFilename(file.getOriginalFilename());
			picture.setUrl(filePath);
			picture.setUpload_time(new Date());
			picture.setStatus(0);
			picService.saveOrUpdate(picture);
			String webpath = "http://192.168.10.4:1888/img/pic/" + file.getOriginalFilename();
			file.transferTo(new File(filePath));
			List<String> url_list = new ArrayList<>();
			url_list.add(webpath);
			url_list.add(filePath);
			return R.data(url_list);
		} catch (Exception e) {
			e.printStackTrace();
			return R.data("文件上传失败");
		}

	}

	@GetMapping("/getpic")
	@ApiOperationSupport(order=1)
	@ApiOperation(value="识别图片",notes="需要传入图片地址")
	public R getpic(@RequestParam("imagePath") String pic_path) throws Exception {
		System.out.println(pic_path);
//		MvpBcApi mvpBcApi = new MvpBcApi();
//		BcResult bcResult = mvpBcApi.mvpBcRead(pic_path);//首先配置环境变量MVP_HOME,变量的值为 'mvplib' 的存放路径,使用System.getenv("MVP_HOME")获取值
//		String[] parts = pic_path.split("/");
//		String filename = parts[parts.length - 1];
//		String filePath = "D:/iot-saber/public/img/pic/" + filename;
//		ToolInterface.instance.mvpWriteImage(filePath,bcResult.getImg());
//		Picture picture = new Picture();
//		picture.setFilename(filename);
//		picture.setUrl(filePath);
//		picture.setUpload_time(new Date());
//		picture.setStatus(0);
//		picService.saveOrUpdate(picture);
//		String after_url = "http://192.168.10.4:1888/img/pic_after/" + filename;
//		return R.data(after_url);
		return  R.data("识别成功" );
	}

}
