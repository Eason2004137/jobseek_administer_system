package net.web.web.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.io.Serializable;
import net.web.framework.common.utils.DateUtils;
import java.util.Date;

/**
* 面试通知表
*
* @author admin admin@126.com
* @since 1.0.0 2026-03-23
*/
@Data
@Schema(description = "面试通知表")
public class InterviewNoticeVO implements Serializable {
	private static final long serialVersionUID = 1L;

	@Schema(description = "主键ID")
	private Integer id;



	@Schema(description = "关联的投递记录ID")
	private Integer applicationId;



	@Schema(description = "面试时间")
	@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date interviewTime;



	@Schema(description = "面试地点")
	private String interviewLocation;



	@Schema(description = "面试官姓名")
	private String interviewerName;



	@Schema(description = "面试官联系方式")
	private String interviewerContact;



	@Schema(description = "通知状态(0-未发送 1-已发送 2-已确认 3-已拒绝)")
	private Integer noticeStatus;



	@Schema(description = "通知内容")
	private String noticeContent;



	@Schema(description = "创建时间")
	@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date createTime;




}