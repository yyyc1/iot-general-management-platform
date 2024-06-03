package org.springblade.desk.wrapper;

import jdk.nashorn.internal.runtime.regexp.JoniRegExp;
import org.springblade.core.mp.support.BaseEntityWrapper;
import org.springblade.core.tool.utils.BeanUtil;
import org.springblade.core.tool.utils.ImageUtil;
import org.springblade.desk.entity.DataCode;
import org.springblade.desk.vo.DataCodeVO;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;


public class DataCodeWrapper extends BaseEntityWrapper<DataCode, DataCodeVO> {

	public static DataCodeWrapper build() {
		return new DataCodeWrapper();
	}

	@Override
	public DataCodeVO entityVO(DataCode dataCode) {
		DataCodeVO dataCodeVO = BeanUtil.copy(dataCode, DataCodeVO.class);
		String imagePath = dataCode.getPathBefore();
		File file = new File(imagePath);
        try {
            URL u = file.toURI().toURL();
			dataCodeVO.setUrl_before(String.valueOf(u));
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        return dataCodeVO;
	}
}
