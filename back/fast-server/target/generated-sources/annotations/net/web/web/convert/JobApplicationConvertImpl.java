package net.web.web.convert;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import net.web.web.entity.JobApplicationEntity;
import net.web.web.vo.JobApplicationVO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T23:59:56+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class JobApplicationConvertImpl implements JobApplicationConvert {

    @Override
    public JobApplicationEntity convert(JobApplicationVO vo) {
        if ( vo == null ) {
            return null;
        }

        JobApplicationEntity jobApplicationEntity = new JobApplicationEntity();

        jobApplicationEntity.setApplicantId( vo.getApplicantId() );
        jobApplicationEntity.setApplicationStatus( vo.getApplicationStatus() );
        jobApplicationEntity.setApplicationTime( vo.getApplicationTime() );
        jobApplicationEntity.setCoverLetter( vo.getCoverLetter() );
        jobApplicationEntity.setId( vo.getId() );
        jobApplicationEntity.setJobId( vo.getJobId() );
        jobApplicationEntity.setResumeId( vo.getResumeId() );

        return jobApplicationEntity;
    }

    @Override
    public JobApplicationVO convert(JobApplicationEntity entity) {
        if ( entity == null ) {
            return null;
        }

        JobApplicationVO jobApplicationVO = new JobApplicationVO();

        jobApplicationVO.setApplicantId( entity.getApplicantId() );
        jobApplicationVO.setApplicationStatus( entity.getApplicationStatus() );
        jobApplicationVO.setApplicationTime( entity.getApplicationTime() );
        jobApplicationVO.setCoverLetter( entity.getCoverLetter() );
        jobApplicationVO.setId( entity.getId() );
        jobApplicationVO.setJobId( entity.getJobId() );
        jobApplicationVO.setResumeId( entity.getResumeId() );

        return jobApplicationVO;
    }

    @Override
    public List<JobApplicationVO> convertList(List<JobApplicationEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<JobApplicationVO> list1 = new ArrayList<JobApplicationVO>( list.size() );
        for ( JobApplicationEntity jobApplicationEntity : list ) {
            list1.add( convert( jobApplicationEntity ) );
        }

        return list1;
    }
}
