package net.web.web.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import net.web.framework.common.query.Query;

import java.util.Date;

/**
* 招聘职位表查询
*
* @author admin admin@126.com
* @since 1.0.0 2026-03-23
*/
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "招聘职位表查询")
public class JobPostingQuery extends Query {

    @Schema(description = "关联的企业用户ID")
    private Integer companyId;
    @Schema(description = "职位名称")
    private String jobTitle;
    @Schema(description = "职位描述")
    private String jobDescription;
    @Schema(description = "职位要求")
    private String requirements;
    @Schema(description = "薪资范围")
    private String salaryRange;
    @Schema(description = "工作地点")
    private String workLocation;
    @Schema(description = "状态(1-发布中 2-已下架 3-已招满)")
    private Integer status;
}