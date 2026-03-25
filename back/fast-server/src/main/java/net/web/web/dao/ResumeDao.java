package net.web.web.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import net.web.framework.common.dao.BaseDao;
import net.web.web.entity.ResumeEntity;
import net.web.web.vo.ResumeVO;
import net.web.web.query.ResumeQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
/**
* 求职者简历表
*
*/
@Mapper
public interface ResumeDao extends BaseDao<ResumeEntity> {
    List<ResumeVO> selectPageList(IPage page, @Param("vo") ResumeQuery query);
}