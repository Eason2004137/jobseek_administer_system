package net.web.web.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import net.web.framework.common.utils.DateUtils;
import java.util.Date;

/**
 * 企业信息表
 */

@Data
@TableName("company_profile")
public class CompanyProfileEntity {
	/**
	* 主键ID
	*/
	@TableId(type = IdType.AUTO)
	private Integer id;

	/**
	* 关联的企业用户ID
	*/
	private Integer userId;

	/**
	* 企业名称
	*/
	private String companyName;

	/**
	* 企业简介
	*/
	private String companyDescription;

	/**
	* 所属行业
	*/
	private String industry;

	/**
	* 企业规模
	*/
	private String companySize;

	/**
	* 企业LogoURL
	*/
	private String companyLogo;

	/**
	* 联系人
	*/
	private String contactPerson;

	/**
	* 联系电话
	*/
	private String contactPhone;

	/**
	* 企业地址
	*/
	private String companyAddress;

	/**
	* 创建时间
	*/
		@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date createTime;

	/**
	* 更新时间
	*/
		@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date updateTime;

}