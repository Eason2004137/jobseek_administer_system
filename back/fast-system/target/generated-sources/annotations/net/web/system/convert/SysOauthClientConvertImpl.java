package net.web.system.convert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Generated;
import net.web.system.entity.SysOauthClientEntity;
import net.web.system.vo.SysOauthClientVO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T23:59:54+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class SysOauthClientConvertImpl implements SysOauthClientConvert {

    @Override
    public SysOauthClientVO convert(SysOauthClientEntity entity) {
        if ( entity == null ) {
            return null;
        }

        SysOauthClientVO sysOauthClientVO = new SysOauthClientVO();

        sysOauthClientVO.setAccessTokenValidity( entity.getAccessTokenValidity() );
        sysOauthClientVO.setAdditionalInformation( entity.getAdditionalInformation() );
        sysOauthClientVO.setAuthorities( entity.getAuthorities() );
        String[] authorizedGrantTypes = entity.getAuthorizedGrantTypes();
        if ( authorizedGrantTypes != null ) {
            sysOauthClientVO.setAuthorizedGrantTypes( Arrays.copyOf( authorizedGrantTypes, authorizedGrantTypes.length ) );
        }
        sysOauthClientVO.setAutoapprove( entity.getAutoapprove() );
        sysOauthClientVO.setClientId( entity.getClientId() );
        sysOauthClientVO.setClientSecret( entity.getClientSecret() );
        sysOauthClientVO.setCreateTime( entity.getCreateTime() );
        sysOauthClientVO.setId( entity.getId() );
        sysOauthClientVO.setRefreshTokenValidity( entity.getRefreshTokenValidity() );
        sysOauthClientVO.setResourceIds( entity.getResourceIds() );
        sysOauthClientVO.setScope( entity.getScope() );
        sysOauthClientVO.setWebServerRedirectUri( entity.getWebServerRedirectUri() );

        return sysOauthClientVO;
    }

    @Override
    public SysOauthClientEntity convert(SysOauthClientVO vo) {
        if ( vo == null ) {
            return null;
        }

        SysOauthClientEntity sysOauthClientEntity = new SysOauthClientEntity();

        sysOauthClientEntity.setId( vo.getId() );
        sysOauthClientEntity.setCreateTime( vo.getCreateTime() );
        sysOauthClientEntity.setAccessTokenValidity( vo.getAccessTokenValidity() );
        sysOauthClientEntity.setAdditionalInformation( vo.getAdditionalInformation() );
        sysOauthClientEntity.setAuthorities( vo.getAuthorities() );
        String[] authorizedGrantTypes = vo.getAuthorizedGrantTypes();
        if ( authorizedGrantTypes != null ) {
            sysOauthClientEntity.setAuthorizedGrantTypes( Arrays.copyOf( authorizedGrantTypes, authorizedGrantTypes.length ) );
        }
        sysOauthClientEntity.setAutoapprove( vo.getAutoapprove() );
        sysOauthClientEntity.setClientId( vo.getClientId() );
        sysOauthClientEntity.setClientSecret( vo.getClientSecret() );
        sysOauthClientEntity.setRefreshTokenValidity( vo.getRefreshTokenValidity() );
        sysOauthClientEntity.setResourceIds( vo.getResourceIds() );
        sysOauthClientEntity.setScope( vo.getScope() );
        sysOauthClientEntity.setWebServerRedirectUri( vo.getWebServerRedirectUri() );

        return sysOauthClientEntity;
    }

    @Override
    public List<SysOauthClientVO> convertList(List<SysOauthClientEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<SysOauthClientVO> list1 = new ArrayList<SysOauthClientVO>( list.size() );
        for ( SysOauthClientEntity sysOauthClientEntity : list ) {
            list1.add( convert( sysOauthClientEntity ) );
        }

        return list1;
    }
}
