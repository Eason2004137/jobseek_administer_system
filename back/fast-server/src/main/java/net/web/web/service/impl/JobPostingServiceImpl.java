package net.web.web.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.impl.BaseServiceImpl;
import net.web.web.convert.JobPostingConvert;
import net.web.web.entity.JobPostingEntity;
import net.web.web.query.JobPostingQuery;
import net.web.web.vo.JobPostingVO;
import net.web.web.dao.JobPostingDao;
import net.web.web.service.JobPostingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 招聘职位表
 *
 * @author admin admin@126.com
 * @since 1.0.0 2026-03-23
 */
@Service
@AllArgsConstructor
public class JobPostingServiceImpl extends BaseServiceImpl<JobPostingDao, JobPostingEntity> implements JobPostingService {

    @Override
    public PageResult<JobPostingVO> page(JobPostingQuery query) {
        List<JobPostingVO> list = baseMapper.selectPageList( getPage(query), query);

        return new PageResult<>(list,getPage(query).getTotal());
    }

    private LambdaQueryWrapper<JobPostingEntity> getWrapper(JobPostingQuery query){
        LambdaQueryWrapper<JobPostingEntity> wrapper = Wrappers.lambdaQuery();
        return wrapper;
    }

    @Override
    public void save(JobPostingVO vo) {
        JobPostingEntity entity = JobPostingConvert.INSTANCE.convert(vo);

        baseMapper.insert(entity);
    }

    @Override
    public void update(JobPostingVO vo) {
        JobPostingEntity entity = JobPostingConvert.INSTANCE.convert(vo);

        updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(List<Long> idList) {
        removeByIds(idList);
    }

}