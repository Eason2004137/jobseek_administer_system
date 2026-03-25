package net.web.web.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.impl.BaseServiceImpl;
import net.web.web.convert.CompanyProfileConvert;
import net.web.web.entity.CompanyProfileEntity;
import net.web.web.query.CompanyProfileQuery;
import net.web.web.vo.CompanyProfileVO;
import net.web.web.dao.CompanyProfileDao;
import net.web.web.service.CompanyProfileService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 企业信息表
 *
 * @author admin admin@126.com
 * @since 1.0.0 2026-03-23
 */
@Service
@AllArgsConstructor
public class CompanyProfileServiceImpl extends BaseServiceImpl<CompanyProfileDao, CompanyProfileEntity> implements CompanyProfileService {

    @Override
    public PageResult<CompanyProfileVO> page(CompanyProfileQuery query) {
        List<CompanyProfileVO> list = baseMapper.selectPageList( getPage(query), query);

        return new PageResult<>(list,getPage(query).getTotal());
    }

    private LambdaQueryWrapper<CompanyProfileEntity> getWrapper(CompanyProfileQuery query){
        LambdaQueryWrapper<CompanyProfileEntity> wrapper = Wrappers.lambdaQuery();
        return wrapper;
    }

    @Override
    public void save(CompanyProfileVO vo) {
        CompanyProfileEntity entity = CompanyProfileConvert.INSTANCE.convert(vo);

        baseMapper.insert(entity);
    }

    @Override
    public void update(CompanyProfileVO vo) {
        CompanyProfileEntity entity = CompanyProfileConvert.INSTANCE.convert(vo);

        updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(List<Long> idList) {
        removeByIds(idList);
    }

}