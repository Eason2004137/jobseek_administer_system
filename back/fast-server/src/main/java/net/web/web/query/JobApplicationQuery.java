package net.web.web.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import net.web.framework.common.query.Query;

import java.util.Date;

/**
* 职位投递记录表查询
*
* @author admin admin@126.com
* @since 1.0.0 2026-03-23
*/
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "职位投递记录表查询")
public class JobApplicationQuery extends Query {

    @Schema(description = "关联的职位ID")
    private Integer jobId;
    @Schema(description = "关联的简历ID")
    private Integer resumeId;
    @Schema(description = "求职者用户ID")
    private Integer applicantId;
    @Schema(description = "投递状态(0-待处理 1-已查看 2-已拒绝 3-面试中 4-已录用 5-已放弃)")
    private Integer applicationStatus;
    @Schema(description = "求职信")
    private String coverLetter;
}