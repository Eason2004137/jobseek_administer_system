package net.web.web.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import net.web.framework.common.query.Query;

import java.util.Date;

/**
* 求职者简历表查询
*
* @author admin admin@126.com
* @since 1.0.0 2026-03-23
*/
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "求职者简历表查询")
public class ResumeQuery extends Query {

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
}