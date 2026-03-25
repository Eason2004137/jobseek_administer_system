package net.web.system.service;

import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.BaseService;
import net.web.system.entity.SysRoleEntity;
import net.web.system.query.SysRoleQuery;
import net.web.system.vo.SysRoleVO;

import java.util.List;

/**
 * 角色
 * 
 * @author 
 */
public interface SysRoleService extends BaseService<SysRoleEntity> {

	PageResult<SysRoleVO> page(SysRoleQuery query);

	List<SysRoleVO> getList(SysRoleQuery query);

	void save(SysRoleVO vo);

	void update(SysRoleVO vo);

	void delete(List<Long> idList);
}
