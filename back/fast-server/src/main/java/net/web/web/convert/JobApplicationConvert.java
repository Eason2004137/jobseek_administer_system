package net.web.web.convert;

import net.web.web.entity.JobApplicationEntity;
import net.web.web.vo.JobApplicationVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
* 职位投递记录表
*
*/
@Mapper
public interface JobApplicationConvert {
    JobApplicationConvert INSTANCE = Mappers.getMapper(JobApplicationConvert.class);

    JobApplicationEntity convert(JobApplicationVO vo);

    JobApplicationVO convert(JobApplicationEntity entity);

    List<JobApplicationVO> convertList(List<JobApplicationEntity> list);

}