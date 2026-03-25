package net.web.web.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.io.Serializable;
import net.web.framework.common.utils.DateUtils;
import java.util.Date;

/**
* 求职者简历表
*
* @author admin admin@126.com
* @since 1.0.0 2026-03-23
*/
@Data
@Schema(description = "求职者简历表")
public class ResumeVO implements Serializable {
	private static final long serialVersionUID = 1L;

	@Schema(description = "主键ID")
	private Integer id;



	@Schema(description = "关联的求职者用户ID")
	private Integer userId;



	@Schema(description = "个人简介")
	private String personalSummary;



	@Schema(description = "教育背景(JSON格式存储)")
	private String educationBackground;



	@Schema(description = "工作经历(JSON格式存储)")
	private String workExperience;



	@Schema(description = "技能列表")
	private String skills;



	@Schema(description = "创建时间")
	@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date createTime;



	@Schema(description = "更新时间")
	@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date updateTime;




}