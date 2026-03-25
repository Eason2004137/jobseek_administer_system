package net.web.web.convert;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import net.web.web.entity.CompanyProfileEntity;
import net.web.web.vo.CompanyProfileVO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T23:59:56+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class CompanyProfileConvertImpl implements CompanyProfileConvert {

    @Override
    public CompanyProfileEntity convert(CompanyProfileVO vo) {
        if ( vo == null ) {
            return null;
        }

        CompanyProfileEntity companyProfileEntity = new CompanyProfileEntity();

        companyProfileEntity.setCompanyAddress( vo.getCompanyAddress() );
        companyProfileEntity.setCompanyDescription( vo.getCompanyDescription() );
        companyProfileEntity.setCompanyLogo( vo.getCompanyLogo() );
        companyProfileEntity.setCompanyName( vo.getCompanyName() );
        companyProfileEntity.setCompanySize( vo.getCompanySize() );
        companyProfileEntity.setContactPerson( vo.getContactPerson() );
        companyProfileEntity.setContactPhone( vo.getContactPhone() );
        companyProfileEntity.setCreateTime( vo.getCreateTime() );
        companyProfileEntity.setId( vo.getId() );
        companyProfileEntity.setIndustry( vo.getIndustry() );
        companyProfileEntity.setUpdateTime( vo.getUpdateTime() );
        companyProfileEntity.setUserId( vo.getUserId() );

        return companyProfileEntity;
    }

    @Override
    public CompanyProfileVO convert(CompanyProfileEntity entity) {
        if ( entity == null ) {
            return null;
        }

        CompanyProfileVO companyProfileVO = new CompanyProfileVO();

        companyProfileVO.setCompanyAddress( entity.getCompanyAddress() );
        companyProfileVO.setCompanyDescription( entity.getCompanyDescription() );
        companyProfileVO.setCompanyLogo( entity.getCompanyLogo() );
        companyProfileVO.setCompanyName( entity.getCompanyName() );
        companyProfileVO.setCompanySize( entity.getCompanySize() );
        companyProfileVO.setContactPerson( entity.getContactPerson() );
        companyProfileVO.setContactPhone( entity.getContactPhone() );
        companyProfileVO.setCreateTime( entity.getCreateTime() );
        companyProfileVO.setId( entity.getId() );
        companyProfileVO.setIndustry( entity.getIndustry() );
        companyProfileVO.setUpdateTime( entity.getUpdateTime() );
        companyProfileVO.setUserId( entity.getUserId() );

        return companyProfileVO;
    }

    @Override
    public List<CompanyProfileVO> convertList(List<CompanyProfileEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<CompanyProfileVO> list1 = new ArrayList<CompanyProfileVO>( list.size() );
        for ( CompanyProfileEntity companyProfileEntity : list ) {
            list1.add( convert( companyProfileEntity ) );
        }

        return list1;
    }
}
