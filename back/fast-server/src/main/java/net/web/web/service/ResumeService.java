package net.web.web.service;

import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.BaseService;
import net.web.web.vo.ResumeVO;
import net.web.web.query.ResumeQuery;
import net.web.web.entity.ResumeEntity;

import java.util.List;

/**
 * 求职者简历表
 *
 * @author admin admin@126.com
 * @since 1.0.0 2026-03-23
 */
public interface ResumeService extends BaseService<ResumeEntity> {

    PageResult<ResumeVO> page(ResumeQuery query);

    void save(ResumeVO vo);

    void update(ResumeVO vo);

    void delete(List<Long> idList);
}