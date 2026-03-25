package net.web.web.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.io.Serializable;
import net.web.framework.common.utils.DateUtils;
import java.util.Date;

/**
* 企业信息表
*
* @author admin admin@126.com
* @since 1.0.0 2026-03-23
*/
@Data
@Schema(description = "企业信息表")
public class CompanyProfileVO implements Serializable {
	private static final long serialVersionUID = 1L;

	@Schema(description = "主键ID")
	private Integer id;



	@Schema(description = "关联的企业用户ID")
	private Integer userId;



	@Schema(description = "企业名称")
	private String companyName;



	@Schema(description = "企业简介")
	private String companyDescription;



	@Schema(description = "所属行业")
	private String industry;



	@Schema(description = "企业规模")
	private String companySize;



	@Schema(description = "企业LogoURL")
	private String companyLogo;



	@Schema(description = "联系人")
	private String contactPerson;



	@Schema(description = "联系电话")
	private String contactPhone;



	@Schema(description = "企业地址")
	private String companyAddress;



	@Schema(description = "创建时间")
	@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date createTime;



	@Schema(description = "更新时间")
	@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date updateTime;




}