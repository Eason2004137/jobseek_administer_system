package net.web.web.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import net.web.framework.common.dao.BaseDao;
import net.web.web.entity.CompanyProfileEntity;
import net.web.web.vo.CompanyProfileVO;
import net.web.web.query.CompanyProfileQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
/**
* 企业信息表
*
*/
@Mapper
public interface CompanyProfileDao extends BaseDao<CompanyProfileEntity> {
    List<CompanyProfileVO> selectPageList(IPage page, @Param("vo") CompanyProfileQuery query);
}