package org.springblade.desk.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springblade.core.mp.base.BaseEntity;
import java.util.Date;

@Data
@EqualsAndHashCode()
@TableName("blade_datacode")
public class DataCode {
//	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@ApiModelProperty(value = "主键")
	@TableId(value = "id", type = IdType.AUTO)
	@JsonSerialize(using = ToStringSerializer.class)
	private Long id;

	/**
	 * 标题
	 */
	@ApiModelProperty(value = "tenant_id")
	private String tenantId;

	/**
	 * 处理前图片地址
	 */
	@ApiModelProperty(value = "path_before")


	private String pathBefore;

	/**
	 * 处理后图片地址
	 */
	@ApiModelProperty(value = "path_after")
	private String pathAfter;

	/**
	 * 码个数
	 */
	@ApiModelProperty(value = "img_code_num")
	private Integer imgCodeNum;

	/**
	 * 码信息
	 */
	@ApiModelProperty(value = "img_code_info")
	private String imgCodeInfo;

	/**
	 * 上传时间
	 */
	@ApiModelProperty(value = "upload_time")
	private Date uploadTime;


}
