package net.web.web.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import net.web.framework.common.utils.DateUtils;
import java.util.Date;

/**
 * 职位投递记录表
 */

@Data
@TableName("job_application")
public class JobApplicationEntity {
	/**
	* 主键ID
	*/
	@TableId(type = IdType.AUTO)
	private Integer id;

	/**
	* 关联的职位ID
	*/
	private Integer jobId;

	/**
	* 关联的简历ID
	*/
	private Integer resumeId;

	/**
	* 求职者用户ID
	*/
	private Integer applicantId;

	/**
	* 投递时间
	*/
		@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date applicationTime;

	/**
	* 投递状态(0-待处理 1-已查看 2-已拒绝 3-面试中 4-已录用 5-已放弃)
	*/
	private Integer applicationStatus;

	/**
	* 求职信
	*/
	private String coverLetter;

}