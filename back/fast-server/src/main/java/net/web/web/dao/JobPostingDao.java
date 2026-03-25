package net.web.web.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import net.web.framework.common.dao.BaseDao;
import net.web.web.entity.JobPostingEntity;
import net.web.web.vo.JobPostingVO;
import net.web.web.query.JobPostingQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
/**
* 招聘职位表
*
*/
@Mapper
public interface JobPostingDao extends BaseDao<JobPostingEntity> {
    List<JobPostingVO> selectPageList(IPage page, @Param("vo") JobPostingQuery query);
}