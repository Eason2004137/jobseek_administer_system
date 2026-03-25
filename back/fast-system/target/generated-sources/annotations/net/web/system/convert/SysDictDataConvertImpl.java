package net.web.system.convert;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import net.web.system.entity.SysDictDataEntity;
import net.web.system.vo.SysDictDataVO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T23:59:55+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class SysDictDataConvertImpl implements SysDictDataConvert {

    @Override
    public SysDictDataVO convert(SysDictDataEntity entity) {
        if ( entity == null ) {
            return null;
        }

        SysDictDataVO sysDictDataVO = new SysDictDataVO();

        sysDictDataVO.setCreateTime( entity.getCreateTime() );
        sysDictDataVO.setDictLabel( entity.getDictLabel() );
        sysDictDataVO.setDictTypeId( entity.getDictTypeId() );
        sysDictDataVO.setDictValue( entity.getDictValue() );
        sysDictDataVO.setId( entity.getId() );
        sysDictDataVO.setRemark( entity.getRemark() );
        sysDictDataVO.setSort( entity.getSort() );
        sysDictDataVO.setUpdateTime( entity.getUpdateTime() );

        return sysDictDataVO;
    }

    @Override
    public SysDictDataEntity convert(SysDictDataVO vo) {
        if ( vo == null ) {
            return null;
        }

        SysDictDataEntity sysDictDataEntity = new SysDictDataEntity();

        sysDictDataEntity.setId( vo.getId() );
        sysDictDataEntity.setCreateTime( vo.getCreateTime() );
        sysDictDataEntity.setUpdateTime( vo.getUpdateTime() );
        sysDictDataEntity.setDictLabel( vo.getDictLabel() );
        sysDictDataEntity.setDictTypeId( vo.getDictTypeId() );
        sysDictDataEntity.setDictValue( vo.getDictValue() );
        sysDictDataEntity.setRemark( vo.getRemark() );
        sysDictDataEntity.setSort( vo.getSort() );

        return sysDictDataEntity;
    }

    @Override
    public List<SysDictDataVO> convertList(List<SysDictDataEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<SysDictDataVO> list1 = new ArrayList<SysDictDataVO>( list.size() );
        for ( SysDictDataEntity sysDictDataEntity : list ) {
            list1.add( convert( sysDictDataEntity ) );
        }

        return list1;
    }
}
