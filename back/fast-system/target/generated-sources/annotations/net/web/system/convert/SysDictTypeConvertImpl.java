package net.web.system.convert;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import net.web.system.entity.SysDictTypeEntity;
import net.web.system.vo.SysDictTypeVO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T23:59:55+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class SysDictTypeConvertImpl implements SysDictTypeConvert {

    @Override
    public SysDictTypeVO convert(SysDictTypeEntity entity) {
        if ( entity == null ) {
            return null;
        }

        SysDictTypeVO sysDictTypeVO = new SysDictTypeVO();

        sysDictTypeVO.setCreateTime( entity.getCreateTime() );
        sysDictTypeVO.setDictName( entity.getDictName() );
        sysDictTypeVO.setDictType( entity.getDictType() );
        sysDictTypeVO.setId( entity.getId() );
        sysDictTypeVO.setRemark( entity.getRemark() );
        sysDictTypeVO.setSort( entity.getSort() );
        sysDictTypeVO.setUpdateTime( entity.getUpdateTime() );

        return sysDictTypeVO;
    }

    @Override
    public SysDictTypeEntity convert(SysDictTypeVO vo) {
        if ( vo == null ) {
            return null;
        }

        SysDictTypeEntity sysDictTypeEntity = new SysDictTypeEntity();

        sysDictTypeEntity.setId( vo.getId() );
        sysDictTypeEntity.setCreateTime( vo.getCreateTime() );
        sysDictTypeEntity.setUpdateTime( vo.getUpdateTime() );
        sysDictTypeEntity.setDictName( vo.getDictName() );
        sysDictTypeEntity.setDictType( vo.getDictType() );
        sysDictTypeEntity.setRemark( vo.getRemark() );
        sysDictTypeEntity.setSort( vo.getSort() );

        return sysDictTypeEntity;
    }

    @Override
    public List<SysDictTypeVO> convertList(List<SysDictTypeEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<SysDictTypeVO> list1 = new ArrayList<SysDictTypeVO>( list.size() );
        for ( SysDictTypeEntity sysDictTypeEntity : list ) {
            list1.add( convert( sysDictTypeEntity ) );
        }

        return list1;
    }
}
