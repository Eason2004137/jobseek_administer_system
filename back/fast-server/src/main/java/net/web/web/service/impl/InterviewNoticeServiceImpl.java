package net.web.web.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.impl.BaseServiceImpl;
import net.web.web.convert.InterviewNoticeConvert;
import net.web.web.entity.InterviewNoticeEntity;
import net.web.web.query.InterviewNoticeQuery;
import net.web.web.vo.InterviewNoticeVO;
import net.web.web.dao.InterviewNoticeDao;
import net.web.web.service.InterviewNoticeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 面试通知表
 *
 * @author admin admin@126.com
 * @since 1.0.0 2026-03-23
 */
@Service
@AllArgsConstructor
public class InterviewNoticeServiceImpl extends BaseServiceImpl<InterviewNoticeDao, InterviewNoticeEntity> implements InterviewNoticeService {

    @Override
    public PageResult<InterviewNoticeVO> page(InterviewNoticeQuery query) {
        List<InterviewNoticeVO> list = baseMapper.selectPageList( getPage(query), query);

        return new PageResult<>(list,getPage(query).getTotal());
    }

    private LambdaQueryWrapper<InterviewNoticeEntity> getWrapper(InterviewNoticeQuery query){
        LambdaQueryWrapper<InterviewNoticeEntity> wrapper = Wrappers.lambdaQuery();
        return wrapper;
    }

    @Override
    public void save(InterviewNoticeVO vo) {
        InterviewNoticeEntity entity = InterviewNoticeConvert.INSTANCE.convert(vo);

        baseMapper.insert(entity);
    }

    @Override
    public void update(InterviewNoticeVO vo) {
        InterviewNoticeEntity entity = InterviewNoticeConvert.INSTANCE.convert(vo);

        updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(List<Long> idList) {
        removeByIds(idList);
    }

}