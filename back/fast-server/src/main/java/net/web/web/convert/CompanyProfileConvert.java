package net.web.web.convert;

import net.web.web.entity.CompanyProfileEntity;
import net.web.web.vo.CompanyProfileVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
* 企业信息表
*
*/
@Mapper
public interface CompanyProfileConvert {
    CompanyProfileConvert INSTANCE = Mappers.getMapper(CompanyProfileConvert.class);

    CompanyProfileEntity convert(CompanyProfileVO vo);

    CompanyProfileVO convert(CompanyProfileEntity entity);

    List<CompanyProfileVO> convertList(List<CompanyProfileEntity> list);

}