package org.springblade.desk.wrapper;

import org.springblade.core.mp.support.BaseEntityWrapper;
import org.springblade.core.tool.utils.BeanUtil;
import org.springblade.desk.entity.DataCode;
import org.springblade.desk.entity.Ocr;
import org.springblade.desk.vo.DataCodeVO;
import org.springblade.desk.vo.OcrVO;

public class OcrWrapper extends BaseEntityWrapper<Ocr, OcrVO> {
	public static OcrWrapper build() {
		return new OcrWrapper();
	}
	@Override
	public OcrVO entityVO(Ocr ocr) {
		OcrVO ocrVO = BeanUtil.copy(ocr, OcrVO.class);
		return ocrVO;
	}
}
