package net.web.web.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import net.web.framework.common.utils.DateUtils;
import java.util.Date;

/**
 * 面试通知表
 */

@Data
@TableName("interview_notice")
public class InterviewNoticeEntity {
	/**
	* 主键ID
	*/
	@TableId(type = IdType.AUTO)
	private Integer id;

	/**
	* 关联的投递记录ID
	*/
	private Integer applicationId;

	/**
	* 面试时间
	*/
		@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date interviewTime;

	/**
	* 面试地点
	*/
	private String interviewLocation;

	/**
	* 面试官姓名
	*/
	private String interviewerName;

	/**
	* 面试官联系方式
	*/
	private String interviewerContact;

	/**
	* 通知状态(0-未发送 1-已发送 2-已确认 3-已拒绝)
	*/
	private Integer noticeStatus;

	/**
	* 通知内容
	*/
	private String noticeContent;

	/**
	* 创建时间
	*/
		@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date createTime;

}