package net.web.system.service;

import net.web.framework.common.service.BaseService;
import net.web.system.entity.SysOrgEntity;
import net.web.system.vo.SysOrgVO;

import java.util.List;

/**
 * 机构管理
 * 
 * @author 
 */
public interface SysOrgService extends BaseService<SysOrgEntity> {

	List<SysOrgVO> getList();

	void save(SysOrgVO vo);

	void update(SysOrgVO vo);

	void delete(Long id);

	/**
	 * 根据机构ID，获取子机构ID列表(包含本机构ID)
	 * @param id   机构ID
	 */
	List<Long> getSubOrgIdList(Long id);
}