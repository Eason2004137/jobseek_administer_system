package net.web.web.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import net.web.framework.common.utils.DateUtils;
import java.util.Date;

/**
 * 求职者简历表
 */

@Data
@TableName("resume")
public class ResumeEntity {
	/**
	* 主键ID
	*/
	@TableId(type = IdType.AUTO)
	private Integer id;

	/**
	* 关联的求职者用户ID
	*/
	private Integer userId;

	/**
	* 个人简介
	*/
	private String personalSummary;

	/**
	* 教育背景(JSON格式存储)
	*/
	private String educationBackground;

	/**
	* 工作经历(JSON格式存储)
	*/
	private String workExperience;

	/**
	* 技能列表
	*/
	private String skills;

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