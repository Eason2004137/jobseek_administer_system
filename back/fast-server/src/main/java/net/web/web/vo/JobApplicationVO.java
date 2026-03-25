package net.web.web.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.io.Serializable;
import net.web.framework.common.utils.DateUtils;
import java.util.Date;

/**
* 职位投递记录表
*
* @author admin admin@126.com
* @since 1.0.0 2026-03-23
*/
@Data
@Schema(description = "职位投递记录表")
public class JobApplicationVO implements Serializable {
	private static final long serialVersionUID = 1L;

	@Schema(description = "主键ID")
	private Integer id;



	@Schema(description = "关联的职位ID")
	private Integer jobId;



	@Schema(description = "关联的简历ID")
	private Integer resumeId;



	@Schema(description = "求职者用户ID")
	private Integer applicantId;



	@Schema(description = "投递时间")
	@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date applicationTime;



	@Schema(description = "投递状态(0-待处理 1-已查看 2-已拒绝 3-面试中 4-已录用 5-已放弃)")
	private Integer applicationStatus;



	@Schema(description = "求职信")
	private String coverLetter;




}