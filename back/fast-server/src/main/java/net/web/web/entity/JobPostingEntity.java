package net.web.web.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import net.web.framework.common.utils.DateUtils;
import java.util.Date;

/**
 * 招聘职位表
 */

@Data
@TableName("job_posting")
public class JobPostingEntity {
	/**
	* 主键ID
	*/
	@TableId(type = IdType.AUTO)
	private Integer id;

	/**
	* 关联的企业用户ID
	*/
	private Integer companyId;

	/**
	* 职位名称
	*/
	private String jobTitle;

	/**
	* 职位描述
	*/
	private String jobDescription;

	/**
	* 职位要求
	*/
	private String requirements;

	/**
	* 薪资范围
	*/
	private String salaryRange;

	/**
	* 工作地点
	*/
	private String workLocation;

	/**
	* 状态(1-发布中 2-已下架 3-已招满)
	*/
	private Integer status;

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