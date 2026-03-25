package net.web.web.service;

import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.BaseService;
import net.web.web.vo.JobPostingVO;
import net.web.web.query.JobPostingQuery;
import net.web.web.entity.JobPostingEntity;

import java.util.List;

/**
 * 招聘职位表
 *
 * @author admin admin@126.com
 * @since 1.0.0 2026-03-23
 */
public interface JobPostingService extends BaseService<JobPostingEntity> {

    PageResult<JobPostingVO> page(JobPostingQuery query);

    void save(JobPostingVO vo);

    void update(JobPostingVO vo);

    void delete(List<Long> idList);
}