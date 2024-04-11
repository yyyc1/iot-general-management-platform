package org.springblade.iotrecognition.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import java.util.Date;

import static com.baomidou.mybatisplus.annotation.IdType.AUTO;

@Setter
@Getter
@TableName("blade_pic")
public class Picture {
	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.ASSIGN_ID)
	private Long id;
	/**
	 * 租户id
	 */
	@TableField(value = "tenant_id")
	private Integer tenantId;
	/**
	 *图片名称
	 */
	@TableField(value = "filename")
	private String filename;
	/**
	 *图片位置
	 */
	@TableField(value = "url")
	private String url;
	/**
	 *处理后图片位置
	 */
	@TableField(value = "url_after")
	private String url_after;
	/**
	 *处理后图片位置
	 */
	@TableField(value = "upload_time")
	private Date upload_time;
	/**
	 *处理状态
	 */
	@TableField(value = "status")
	private Integer status;
	/**
	 *业务类型
	 */
	@TableField(value = "biz_type")
	private Integer biz_type;
	/**
	 *返回信息
	 */
	@TableField(value = "json")
	private String json;
}
