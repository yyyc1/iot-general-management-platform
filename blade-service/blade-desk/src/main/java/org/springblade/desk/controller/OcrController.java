package org.springblade.desk.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import mvpapitool.MvpOcrApi;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.springblade.common.tool.ValueProperty;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.mp.support.Query;
import org.springblade.core.tool.api.R;
import org.springblade.desk.entity.DataCode;
import org.springblade.desk.entity.Ocr;
import org.springblade.desk.mapper.OcrMapper;
import org.springblade.desk.service.IOcrService;
import org.springblade.desk.vo.OcrVO;
import org.springblade.desk.wrapper.OcrWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import resulttool.OcrResult;
import springfox.documentation.annotations.ApiIgnore;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;

@ComponentScan("org.springblade.common.tool")
@RestController
@RequestMapping("ocr")
@AllArgsConstructor
public class OcrController extends BladeController {

	@Autowired
	private IOcrService ocrService;
	@Autowired
	ValueProperty valueProperty;
	@Autowired
	private OcrMapper ocrMapper;

	/**
	 * 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 1)
	@ApiOperation(value = "分页", notes = "传入ocr")
	public R<IPage<OcrVO>> list(@ApiIgnore @RequestParam Map<String,Object> ocr, Query query) throws IOException {
		IPage<Ocr> pages = ocrService.page(Condition.getPage(query), Condition.getQueryWrapper(ocr, Ocr.class));
		return R.data(OcrWrapper.build().pageVO(pages));
	}


	/**
	 * 上传/新增
	 */
	@PostMapping("/upload")
	@ApiOperationSupport(order = 2)
	@ApiOperation(value = "上传", notes = "传入ocr")
	public R upload(@RequestParam("file") MultipartFile file) throws Exception {
		Date date = new Date();
		//获取存储文件的文件夹路径
		String path = valueProperty.getOcrImageBefore();
		//获取时间，按照时间命名文件
		String monthDir = new SimpleDateFormat("yyyyMMddHHmmss").format(date);
		//获取原文件名，并从中获取后缀
		String suffix = FilenameUtils.getExtension(file.getOriginalFilename());
		//创建本地文件
		File file1= new File(path + "\\"+monthDir + "." + suffix);

		//保存文件
		FileUtils.copyInputStreamToFile(file.getInputStream(), file1);

//		//ocr识别
		MvpOcrApi mvpOcrApi = new MvpOcrApi();
		OcrResult ocrResult = mvpOcrApi.mvpOcrRead(file1.getPath());

		Ocr ocr = new Ocr();
		ocr.setPathBefore(file1.getPath().split("image\\\\")[1]);
		ocr.setPathAfter(ocrResult.getPathAfter().split("image\\\\")[1]);
		ocr.setStringNum(ocrResult.getImgCodeNum());
		ocr.setStringInfo(ocrResult.getImgCodeInfo().toString());
		ocr.setUploadTime(date);

		ocrMapper.insert(ocr);

		return R.data(ocrResult);

	}


	@PostMapping("/remove")
	@ApiOperationSupport(order = 6)
	@ApiOperation(value = "逻辑删除", notes = "传入ocr")
	public R remove(@ApiParam(value = "主键集合") @RequestParam String ids) {
		String[] idArray = ids.split(",");
		// 对每个id进行操作
		for (String id : idArray) {
			Ocr ocr = ocrService.getById(id);

			String pathBefore = ocr.getPathBefore();
			String pathAfter = ocr.getPathAfter();

			//创建 File 对象
			File fileBefore = new File(valueProperty.getOcrImageBefore() +"\\"+ pathBefore.split("\\\\")[1]);
			File fileAfter = new File(valueProperty.getOcrImageAfter() +"\\"+ pathAfter.split("\\\\")[1]);

			boolean tempBefore = fileBefore.exists() && fileBefore.delete();
			boolean tempAfter = fileAfter.exists() && fileAfter.delete();
		}
		boolean temp = ocrService.removeByIds(Arrays.asList(idArray));

		// 返回操作结果
		return R.status(temp);

	}
}
