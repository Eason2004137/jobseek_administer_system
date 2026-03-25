package net.web.web.service;

import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.BaseService;
import net.web.web.vo.JobApplicationVO;
import net.web.web.query.JobApplicationQuery;
import net.web.web.entity.JobApplicationEntity;

import java.util.List;

/**
 * 职位投递记录表
 *
 * @author admin admin@126.com
 * @since 1.0.0 2026-03-23
 */
public interface JobApplicationService extends BaseService<JobApplicationEntity> {

    PageResult<JobApplicationVO> page(JobApplicationQuery query);

    void save(JobApplicationVO vo);

    void update(JobApplicationVO vo);

    void delete(List<Long> idList);
}