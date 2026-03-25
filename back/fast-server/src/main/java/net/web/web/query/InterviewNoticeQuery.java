package net.web.web.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import net.web.framework.common.query.Query;

import java.util.Date;

/**
* 面试通知表查询
*
* @author admin admin@126.com
* @since 1.0.0 2026-03-23
*/
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "面试通知表查询")
public class InterviewNoticeQuery extends Query {

    @Schema(description = "关联的投递记录ID")
    private Integer applicationId;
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
}