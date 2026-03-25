package net.web.system.service;

import net.web.framework.common.page.PageResult;
import net.web.framework.common.query.Query;
import net.web.framework.common.service.BaseService;
import net.web.system.entity.SysOauthClientEntity;
import net.web.system.vo.SysOauthClientVO;

import java.util.List;

/**
 * 客户端管理
 *
 * @author 
 */
public interface SysOauthClientService extends BaseService<SysOauthClientEntity> {

    PageResult<SysOauthClientVO> page(Query query);

    void save(SysOauthClientVO vo);

    void update(SysOauthClientVO vo);

    void delete(List<Long> idList);
}
