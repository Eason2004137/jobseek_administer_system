package net.web.web.convert;

import net.web.web.entity.ResumeEntity;
import net.web.web.vo.ResumeVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
* 求职者简历表
*
*/
@Mapper
public interface ResumeConvert {
    ResumeConvert INSTANCE = Mappers.getMapper(ResumeConvert.class);

    ResumeEntity convert(ResumeVO vo);

    ResumeVO convert(ResumeEntity entity);

    List<ResumeVO> convertList(List<ResumeEntity> list);

}