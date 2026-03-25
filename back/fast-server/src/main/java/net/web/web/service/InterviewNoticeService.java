package net.web.web.service;

import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.BaseService;
import net.web.web.vo.InterviewNoticeVO;
import net.web.web.query.InterviewNoticeQuery;
import net.web.web.entity.InterviewNoticeEntity;

import java.util.List;

/**
 * 面试通知表
 *
 * @author admin admin@126.com
 * @since 1.0.0 2026-03-23
 */
public interface InterviewNoticeService extends BaseService<InterviewNoticeEntity> {

    PageResult<InterviewNoticeVO> page(InterviewNoticeQuery query);

    void save(InterviewNoticeVO vo);

    void update(InterviewNoticeVO vo);

    void delete(List<Long> idList);
}