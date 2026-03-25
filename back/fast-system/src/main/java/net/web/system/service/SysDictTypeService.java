package net.web.system.service;

import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.BaseService;
import net.web.system.entity.SysDictTypeEntity;
import net.web.system.vo.SysDictVO;
import net.web.system.query.SysDictTypeQuery;
import net.web.system.vo.SysDictTypeVO;

import java.util.List;

/**
 * 数据字典
 *
 * @author 
 */
public interface SysDictTypeService extends BaseService<SysDictTypeEntity> {

    PageResult<SysDictTypeVO> page(SysDictTypeQuery query);

    void save(SysDictTypeVO vo);

    void update(SysDictTypeVO vo);

    void delete(List<Long> idList);

    /**
     * 获取全部字典列表
     */
    List<SysDictVO> getDictList();

}