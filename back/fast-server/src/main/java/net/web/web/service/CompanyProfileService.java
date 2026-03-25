package net.web.web.service;

import net.web.framework.common.page.PageResult;
import net.web.framework.common.service.BaseService;
import net.web.web.vo.CompanyProfileVO;
import net.web.web.query.CompanyProfileQuery;
import net.web.web.entity.CompanyProfileEntity;

import java.util.List;

/**
 * 企业信息表
 *
 * @author admin admin@126.com
 * @since 1.0.0 2026-03-23
 */
public interface CompanyProfileService extends BaseService<CompanyProfileEntity> {

    PageResult<CompanyProfileVO> page(CompanyProfileQuery query);

    void save(CompanyProfileVO vo);

    void update(CompanyProfileVO vo);

    void delete(List<Long> idList);
}