package net.web.system.convert;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import net.web.system.entity.SysRoleEntity;
import net.web.system.vo.SysRoleVO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T23:59:55+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class SysRoleConvertImpl implements SysRoleConvert {

    @Override
    public SysRoleVO convert(SysRoleEntity entity) {
        if ( entity == null ) {
            return null;
        }

        SysRoleVO sysRoleVO = new SysRoleVO();

        sysRoleVO.setCreateTime( entity.getCreateTime() );
        sysRoleVO.setDataScope( entity.getDataScope() );
        sysRoleVO.setId( entity.getId() );
        sysRoleVO.setName( entity.getName() );
        sysRoleVO.setRemark( entity.getRemark() );

        return sysRoleVO;
    }

    @Override
    public SysRoleEntity convert(SysRoleVO vo) {
        if ( vo == null ) {
            return null;
        }

        SysRoleEntity sysRoleEntity = new SysRoleEntity();

        sysRoleEntity.setId( vo.getId() );
        sysRoleEntity.setCreateTime( vo.getCreateTime() );
        sysRoleEntity.setDataScope( vo.getDataScope() );
        sysRoleEntity.setName( vo.getName() );
        sysRoleEntity.setRemark( vo.getRemark() );

        return sysRoleEntity;
    }

    @Override
    public List<SysRoleVO> convertList(List<SysRoleEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<SysRoleVO> list1 = new ArrayList<SysRoleVO>( list.size() );
        for ( SysRoleEntity sysRoleEntity : list ) {
            list1.add( convert( sysRoleEntity ) );
        }

        return list1;
    }
}
