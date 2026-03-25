package net.web.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import net.web.framework.common.page.PageResult;
import net.web.framework.common.query.Query;
import net.web.framework.common.service.impl.BaseServiceImpl;
import net.web.system.convert.SysOauthClientConvert;
import net.web.system.dao.SysOauthClientDao;
import net.web.system.entity.SysOauthClientEntity;
import net.web.system.service.SysOauthClientService;
import net.web.system.vo.SysOauthClientVO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 客户端管理
 *
 * @author 
 */
@Service
public class SysOauthClientServiceImpl extends BaseServiceImpl<SysOauthClientDao, SysOauthClientEntity>
        implements SysOauthClientService {

    @Override
    public PageResult<SysOauthClientVO> page(Query query) {
        IPage<SysOauthClientEntity> page = baseMapper.selectPage(getPage(query), Wrappers.emptyWrapper());

        return new PageResult<>(SysOauthClientConvert.INSTANCE.convertList(page.getRecords()), page.getTotal());
    }

    @Override
    public void save(SysOauthClientVO vo) {
        SysOauthClientEntity entity = SysOauthClientConvert.INSTANCE.convert(vo);
        //entity.setAuthorizedGrantTypes(JsonUtils.toJsonString(vo.getAuthorizedGrantTypes()));

        baseMapper.insert(entity);
    }

    @Override
    public void update(SysOauthClientVO vo) {
        SysOauthClientEntity entity = SysOauthClientConvert.INSTANCE.convert(vo);

        updateById(entity);
    }

    @Override
    public void delete(List<Long> idList) {
        removeByIds(idList);
    }
}
