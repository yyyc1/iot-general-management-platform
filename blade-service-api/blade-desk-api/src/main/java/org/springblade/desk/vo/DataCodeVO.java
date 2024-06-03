package org.springblade.desk.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springblade.desk.entity.DataCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class DataCodeVO extends DataCode {
	public String url_before;
	public String url_after;
}
