package net.web.system.service;

import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.BaseService;
import net.web.system.entity.SysPostEntity;
import net.web.system.query.SysPostQuery;
import net.web.system.vo.SysPostVO;

import java.util.List;

/**
 * 岗位管理
 *
 * @author 
 */
public interface SysPostService extends BaseService<SysPostEntity> {

    PageResult<SysPostVO> page(SysPostQuery query);

    List<SysPostVO> getList();

    void save(SysPostVO vo);

    void update(SysPostVO vo);

    void delete(List<Long> idList);
}