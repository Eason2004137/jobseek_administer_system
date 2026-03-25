package net.web.system.service;

import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.BaseService;
import net.web.system.entity.SysDictDataEntity;
import net.web.system.query.SysDictDataQuery;
import net.web.system.vo.SysDictDataVO;

import java.util.List;

/**
 * 数据字典
 *
 * @author
 */
public interface SysDictDataService extends BaseService<SysDictDataEntity> {

    PageResult<SysDictDataVO> page(SysDictDataQuery query);

    void save(SysDictDataVO vo);

    void update(SysDictDataVO vo);

    void delete(List<Long> idList);

}