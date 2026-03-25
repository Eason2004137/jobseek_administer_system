package net.web.web.convert;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import net.web.web.entity.JobPostingEntity;
import net.web.web.vo.JobPostingVO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T23:59:56+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class JobPostingConvertImpl implements JobPostingConvert {

    @Override
    public JobPostingEntity convert(JobPostingVO vo) {
        if ( vo == null ) {
            return null;
        }

        JobPostingEntity jobPostingEntity = new JobPostingEntity();

        jobPostingEntity.setCompanyId( vo.getCompanyId() );
        jobPostingEntity.setCreateTime( vo.getCreateTime() );
        jobPostingEntity.setId( vo.getId() );
        jobPostingEntity.setJobDescription( vo.getJobDescription() );
        jobPostingEntity.setJobTitle( vo.getJobTitle() );
        jobPostingEntity.setRequirements( vo.getRequirements() );
        jobPostingEntity.setSalaryRange( vo.getSalaryRange() );
        jobPostingEntity.setStatus( vo.getStatus() );
        jobPostingEntity.setUpdateTime( vo.getUpdateTime() );
        jobPostingEntity.setWorkLocation( vo.getWorkLocation() );

        return jobPostingEntity;
    }

    @Override
    public JobPostingVO convert(JobPostingEntity entity) {
        if ( entity == null ) {
            return null;
        }

        JobPostingVO jobPostingVO = new JobPostingVO();

        jobPostingVO.setCompanyId( entity.getCompanyId() );
        jobPostingVO.setCreateTime( entity.getCreateTime() );
        jobPostingVO.setId( entity.getId() );
        jobPostingVO.setJobDescription( entity.getJobDescription() );
        jobPostingVO.setJobTitle( entity.getJobTitle() );
        jobPostingVO.setRequirements( entity.getRequirements() );
        jobPostingVO.setSalaryRange( entity.getSalaryRange() );
        jobPostingVO.setStatus( entity.getStatus() );
        jobPostingVO.setUpdateTime( entity.getUpdateTime() );
        jobPostingVO.setWorkLocation( entity.getWorkLocation() );

        return jobPostingVO;
    }

    @Override
    public List<JobPostingVO> convertList(List<JobPostingEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<JobPostingVO> list1 = new ArrayList<JobPostingVO>( list.size() );
        for ( JobPostingEntity jobPostingEntity : list ) {
            list1.add( convert( jobPostingEntity ) );
        }

        return list1;
    }
}
