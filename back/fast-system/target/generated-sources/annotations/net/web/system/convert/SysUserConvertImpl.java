package net.web.system.convert;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import net.web.framework.security.user.UserDetail;
import net.web.system.entity.SysUserEntity;
import net.web.system.vo.SysUserVO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T23:59:55+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class SysUserConvertImpl implements SysUserConvert {

    @Override
    public SysUserVO convert(SysUserEntity entity) {
        if ( entity == null ) {
            return null;
        }

        SysUserVO sysUserVO = new SysUserVO();

        sysUserVO.setAvatar( entity.getAvatar() );
        sysUserVO.setCreateTime( entity.getCreateTime() );
        sysUserVO.setEmail( entity.getEmail() );
        sysUserVO.setGender( entity.getGender() );
        sysUserVO.setId( entity.getId() );
        sysUserVO.setMobile( entity.getMobile() );
        sysUserVO.setOrgId( entity.getOrgId() );
        sysUserVO.setOrgName( entity.getOrgName() );
        sysUserVO.setPassword( entity.getPassword() );
        sysUserVO.setRealName( entity.getRealName() );
        sysUserVO.setStatus( entity.getStatus() );
        sysUserVO.setSuperAdmin( entity.getSuperAdmin() );
        sysUserVO.setUsername( entity.getUsername() );

        return sysUserVO;
    }

    @Override
    public SysUserEntity convert(SysUserVO vo) {
        if ( vo == null ) {
            return null;
        }

        SysUserEntity sysUserEntity = new SysUserEntity();

        sysUserEntity.setId( vo.getId() );
        sysUserEntity.setCreateTime( vo.getCreateTime() );
        sysUserEntity.setAvatar( vo.getAvatar() );
        sysUserEntity.setEmail( vo.getEmail() );
        sysUserEntity.setGender( vo.getGender() );
        sysUserEntity.setMobile( vo.getMobile() );
        sysUserEntity.setOrgId( vo.getOrgId() );
        sysUserEntity.setOrgName( vo.getOrgName() );
        sysUserEntity.setPassword( vo.getPassword() );
        sysUserEntity.setRealName( vo.getRealName() );
        sysUserEntity.setStatus( vo.getStatus() );
        sysUserEntity.setSuperAdmin( vo.getSuperAdmin() );
        sysUserEntity.setUsername( vo.getUsername() );

        return sysUserEntity;
    }

    @Override
    public SysUserVO convert(UserDetail userDetail) {
        if ( userDetail == null ) {
            return null;
        }

        SysUserVO sysUserVO = new SysUserVO();

        sysUserVO.setAvatar( userDetail.getAvatar() );
        sysUserVO.setCreateTime( userDetail.getCreateTime() );
        sysUserVO.setEmail( userDetail.getEmail() );
        sysUserVO.setGender( userDetail.getGender() );
        sysUserVO.setId( userDetail.getId() );
        sysUserVO.setMobile( userDetail.getMobile() );
        sysUserVO.setOrgId( userDetail.getOrgId() );
        sysUserVO.setPassword( userDetail.getPassword() );
        sysUserVO.setRealName( userDetail.getRealName() );
        sysUserVO.setStatus( userDetail.getStatus() );
        sysUserVO.setSuperAdmin( userDetail.getSuperAdmin() );
        sysUserVO.setUsername( userDetail.getUsername() );

        return sysUserVO;
    }

    @Override
    public UserDetail convertDetail(SysUserEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UserDetail userDetail = new UserDetail();

        userDetail.setId( entity.getId() );
        userDetail.setUsername( entity.getUsername() );
        userDetail.setPassword( entity.getPassword() );
        userDetail.setRealName( entity.getRealName() );
        userDetail.setAvatar( entity.getAvatar() );
        userDetail.setGender( entity.getGender() );
        userDetail.setEmail( entity.getEmail() );
        userDetail.setMobile( entity.getMobile() );
        userDetail.setOrgId( entity.getOrgId() );
        userDetail.setStatus( entity.getStatus() );
        userDetail.setSuperAdmin( entity.getSuperAdmin() );
        userDetail.setCreateTime( entity.getCreateTime() );

        return userDetail;
    }

    @Override
    public List<SysUserVO> convertList(List<SysUserEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<SysUserVO> list1 = new ArrayList<SysUserVO>( list.size() );
        for ( SysUserEntity sysUserEntity : list ) {
            list1.add( convert( sysUserEntity ) );
        }

        return list1;
    }
}
