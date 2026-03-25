package net.web.web.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import net.web.framework.common.dao.BaseDao;
import net.web.web.entity.JobApplicationEntity;
import net.web.web.vo.JobApplicationVO;
import net.web.web.query.JobApplicationQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
/**
* 职位投递记录表
*
*/
@Mapper
public interface JobApplicationDao extends BaseDao<JobApplicationEntity> {
    List<JobApplicationVO> selectPageList(IPage page, @Param("vo") JobApplicationQuery query);
}