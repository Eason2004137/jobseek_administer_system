package net.web.web.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.impl.BaseServiceImpl;
import net.web.web.convert.ResumeConvert;
import net.web.web.entity.ResumeEntity;
import net.web.web.query.ResumeQuery;
import net.web.web.vo.ResumeVO;
import net.web.web.dao.ResumeDao;
import net.web.web.service.ResumeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 求职者简历表
 *
 * @author admin admin@126.com
 * @since 1.0.0 2026-03-23
 */
@Service
@AllArgsConstructor
public class ResumeServiceImpl extends BaseServiceImpl<ResumeDao, ResumeEntity> implements ResumeService {

    @Override
    public PageResult<ResumeVO> page(ResumeQuery query) {
        List<ResumeVO> list = baseMapper.selectPageList( getPage(query), query);

        return new PageResult<>(list,getPage(query).getTotal());
    }

    private LambdaQueryWrapper<ResumeEntity> getWrapper(ResumeQuery query){
        LambdaQueryWrapper<ResumeEntity> wrapper = Wrappers.lambdaQuery();
        return wrapper;
    }

    @Override
    public void save(ResumeVO vo) {
        ResumeEntity entity = ResumeConvert.INSTANCE.convert(vo);

        baseMapper.insert(entity);
    }

    @Override
    public void update(ResumeVO vo) {
        ResumeEntity entity = ResumeConvert.INSTANCE.convert(vo);

        updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(List<Long> idList) {
        removeByIds(idList);
    }

}