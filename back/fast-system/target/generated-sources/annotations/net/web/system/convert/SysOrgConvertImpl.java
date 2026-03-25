package net.web.system.convert;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import net.web.system.entity.SysOrgEntity;
import net.web.system.vo.SysOrgVO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T23:59:54+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class SysOrgConvertImpl implements SysOrgConvert {

    @Override
    public SysOrgEntity convert(SysOrgVO vo) {
        if ( vo == null ) {
            return null;
        }

        SysOrgEntity sysOrgEntity = new SysOrgEntity();

        sysOrgEntity.setId( vo.getId() );
        sysOrgEntity.setCreateTime( vo.getCreateTime() );
        sysOrgEntity.setName( vo.getName() );
        sysOrgEntity.setParentName( vo.getParentName() );
        sysOrgEntity.setPid( vo.getPid() );
        sysOrgEntity.setSort( vo.getSort() );

        return sysOrgEntity;
    }

    @Override
    public SysOrgVO convert(SysOrgEntity entity) {
        if ( entity == null ) {
            return null;
        }

        SysOrgVO sysOrgVO = new SysOrgVO();

        sysOrgVO.setId( entity.getId() );
        sysOrgVO.setPid( entity.getPid() );
        sysOrgVO.setCreateTime( entity.getCreateTime() );
        sysOrgVO.setName( entity.getName() );
        sysOrgVO.setParentName( entity.getParentName() );
        sysOrgVO.setSort( entity.getSort() );

        return sysOrgVO;
    }

    @Override
    public List<SysOrgVO> convertList(List<SysOrgEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<SysOrgVO> list1 = new ArrayList<SysOrgVO>( list.size() );
        for ( SysOrgEntity sysOrgEntity : list ) {
            list1.add( convert( sysOrgEntity ) );
        }

        return list1;
    }
}
