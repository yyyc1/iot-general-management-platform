package org.springblade.iotrecognition.controller;


import lombok.AllArgsConstructor;
import org.springblade.core.tool.api.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springblade.iotrecognition.entity.Picture;
import org.springblade.iotrecognition.service.IPicService;

import java.io.File;
import java.io.IOException;
import java.util.Date;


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
		String filePath = "C:/Users/admin/Desktop/iot-saber-master/iot-saber-master/public/img/" + file.getOriginalFilename();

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
			String webpath = "http://192.168.10.12:1888/img/" + file.getOriginalFilename();
			file.transferTo(new File(filePath));
			return R.data(webpath);
		} catch (IOException e) {
			e.printStackTrace();
			return R.data("文件上传失败");
		}


	}
}
