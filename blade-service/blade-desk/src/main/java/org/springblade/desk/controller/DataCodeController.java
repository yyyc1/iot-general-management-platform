package org.springblade.desk.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import lombok.Data;
import mvpapitool.MvpBcApi;
import mvpapitool.MvpDcApi;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.springblade.common.tool.ValueProperty;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.mp.support.Query;
import org.springblade.core.tool.api.R;
import org.springblade.core.tool.utils.Func;
import org.springblade.desk.entity.DataCode;
import org.springblade.desk.entity.Notice;
import org.springblade.desk.mapper.DataCodeMapper;
import org.springblade.desk.service.IDataCodeService;
import org.springblade.desk.vo.DataCodeVO;
import org.springblade.desk.vo.NoticeVO;
import org.springblade.desk.wrapper.DataCodeWrapper;
import org.springblade.desk.wrapper.NoticeWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import readcode.datacode.param.MvpDcCodeInfo;
import resulttool.BcResult;
import resulttool.DcResult;
import springfox.documentation.annotations.ApiIgnore;
import toolinterface.ToolInterface;
import toolinterface.param.MvpPoint;

import java.io.File;
import java.io.IOException;

import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;


@ComponentScan("org.springblade.common.tool")
@RestController
@RequestMapping("dataCode")
@AllArgsConstructor
public class DataCodeController extends BladeController {
	@Autowired
	private IDataCodeService dataCodeService;
	@Autowired
	ValueProperty valueProperty;
	@Autowired
	private DataCodeMapper dataCodeMapper;


	/**
	 * 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 1)
	@ApiOperation(value = "分页", notes = "传入dataCode")
	public R<IPage<DataCodeVO>> list(@ApiIgnore @RequestParam Map<String,Object> dataCode,Query query) throws IOException {
		IPage<DataCode> pages = dataCodeService.page(Condition.getPage(query), Condition.getQueryWrapper(dataCode, DataCode.class));
		return R.data(DataCodeWrapper.build().pageVO(pages));
	}


	/**
	 * 上传/新增
	 */
	@PostMapping("/upload")
	@ApiOperationSupport(order = 2)
	@ApiOperation(value = "上传", notes = "传入dataCode")
	public R upload(@RequestParam("file") MultipartFile file) throws Exception {
		Date date = new Date();
		//获取存储文件的文件夹路径
		String path = valueProperty.getDataCodeImageBefore();
		//获取时间，按照时间命名文件
		String monthDir = new SimpleDateFormat("yyyyMMddHHmmss").format(date);
		//获取原文件名，并从中获取后缀
		String suffix = FilenameUtils.getExtension(file.getOriginalFilename());
		//创建本地文件
		File file1= new File(path + "\\"+monthDir + "." + suffix);

		//保存文件
		FileUtils.copyInputStreamToFile(file.getInputStream(), file1);

//		//识别二维码
		MvpDcApi mvpDcApi =new MvpDcApi();
		DcResult dcResult = mvpDcApi.mvpDcRead(file1.getPath());

		DataCode dataCode = new DataCode();
		dataCode.setPathBefore(file1.getPath().split("image\\\\")[1]);
		dataCode.setPathAfter(dcResult.getPathAfter().split("image\\\\")[1]);
		dataCode.setImgCodeNum(dcResult.getImgCodeNum());
		dataCode.setImgCodeInfo(dcResult.getImgCodeInfo().toString());
		dataCode.setUploadTime(date);

		dataCodeMapper.insert(dataCode);

		return R.data(dcResult);

	}

	@PostMapping("/remove")
	@ApiOperationSupport(order = 6)
	@ApiOperation(value = "逻辑删除", notes = "传入dataCode")
	public R remove(@ApiParam(value = "主键集合") @RequestParam String ids) {
		String[] idArray = ids.split(",");
		// 对每个id进行操作
		for (String id : idArray) {
			DataCode dataCode = dataCodeService.getById(id);

			String pathBefore = dataCode.getPathBefore();
			String pathAfter = dataCode.getPathAfter();

		 	//创建 File 对象
			File fileBefore = new File(valueProperty.getDataCodeImageBefore() +"\\"+ pathBefore.split("\\\\")[1]);
			File fileAfter = new File(valueProperty.getDataCodeImageAfter() +"\\"+ pathAfter.split("\\\\")[1]);

			boolean tempBefore = fileBefore.exists() && fileBefore.delete();
			boolean tempAfter = fileAfter.exists() && fileAfter.delete();
		}
		boolean temp = dataCodeService.removeByIds(Arrays.asList(idArray));

		// 返回操作结果
		return R.status(temp);

	}


}
