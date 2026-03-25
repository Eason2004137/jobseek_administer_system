package net.web.web.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import net.web.framework.common.query.Query;

import java.util.Date;

/**
* 企业信息表查询
*
* @author admin admin@126.com
* @since 1.0.0 2026-03-23
*/
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "企业信息表查询")
public class CompanyProfileQuery extends Query {

    @Schema(description = "关联的企业用户ID")
    private Integer userId;
    @Schema(description = "企业名称")
    private String companyName;
    @Schema(description = "企业简介")
    private String companyDescription;
    @Schema(description = "所属行业")
    private String industry;
    @Schema(description = "企业规模")
    private String companySize;
    @Schema(description = "企业LogoURL")
    private String companyLogo;
    @Schema(description = "联系人")
    private String contactPerson;
    @Schema(description = "联系电话")
    private String contactPhone;
    @Schema(description = "企业地址")
    private String companyAddress;
}