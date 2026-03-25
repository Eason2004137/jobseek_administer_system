package net.web.web.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.impl.BaseServiceImpl;
import net.web.web.convert.JobApplicationConvert;
import net.web.web.entity.JobApplicationEntity;
import net.web.web.query.JobApplicationQuery;
import net.web.web.vo.JobApplicationVO;
import net.web.web.dao.JobApplicationDao;
import net.web.web.service.JobApplicationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 职位投递记录表
 *
 * @author admin admin@126.com
 * @since 1.0.0 2026-03-23
 */
@Service
@AllArgsConstructor
public class JobApplicationServiceImpl extends BaseServiceImpl<JobApplicationDao, JobApplicationEntity> implements JobApplicationService {

    @Override
    public PageResult<JobApplicationVO> page(JobApplicationQuery query) {
        List<JobApplicationVO> list = baseMapper.selectPageList( getPage(query), query);

        return new PageResult<>(list,getPage(query).getTotal());
    }

    private LambdaQueryWrapper<JobApplicationEntity> getWrapper(JobApplicationQuery query){
        LambdaQueryWrapper<JobApplicationEntity> wrapper = Wrappers.lambdaQuery();
        return wrapper;
    }

    @Override
    public void save(JobApplicationVO vo) {
        JobApplicationEntity entity = JobApplicationConvert.INSTANCE.convert(vo);

        baseMapper.insert(entity);
    }

    @Override
    public void update(JobApplicationVO vo) {
        JobApplicationEntity entity = JobApplicationConvert.INSTANCE.convert(vo);

        updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(List<Long> idList) {
        removeByIds(idList);
    }

}