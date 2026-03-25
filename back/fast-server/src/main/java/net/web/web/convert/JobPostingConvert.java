package net.web.web.convert;

import net.web.web.entity.JobPostingEntity;
import net.web.web.vo.JobPostingVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
* 招聘职位表
*
*/
@Mapper
public interface JobPostingConvert {
    JobPostingConvert INSTANCE = Mappers.getMapper(JobPostingConvert.class);

    JobPostingEntity convert(JobPostingVO vo);

    JobPostingVO convert(JobPostingEntity entity);

    List<JobPostingVO> convertList(List<JobPostingEntity> list);

}