package net.web.web.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.io.Serializable;
import net.web.framework.common.utils.DateUtils;
import java.util.Date;

/**
* 招聘职位表
*
* @author admin admin@126.com
* @since 1.0.0 2026-03-23
*/
@Data
@Schema(description = "招聘职位表")
public class JobPostingVO implements Serializable {
	private static final long serialVersionUID = 1L;

	@Schema(description = "主键ID")
	private Integer id;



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



	@Schema(description = "创建时间")
	@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date createTime;



	@Schema(description = "更新时间")
	@JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)
	private Date updateTime;




}