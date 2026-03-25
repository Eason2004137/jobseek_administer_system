package net.web.web.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import net.web.framework.common.dao.BaseDao;
import net.web.web.entity.InterviewNoticeEntity;
import net.web.web.vo.InterviewNoticeVO;
import net.web.web.query.InterviewNoticeQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
/**
* 面试通知表
*
*/
@Mapper
public interface InterviewNoticeDao extends BaseDao<InterviewNoticeEntity> {
    List<InterviewNoticeVO> selectPageList(IPage page, @Param("vo") InterviewNoticeQuery query);
}