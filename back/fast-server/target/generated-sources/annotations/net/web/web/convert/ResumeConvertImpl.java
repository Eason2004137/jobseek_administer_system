package net.web.web.convert;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import net.web.web.entity.ResumeEntity;
import net.web.web.vo.ResumeVO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T23:59:56+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class ResumeConvertImpl implements ResumeConvert {

    @Override
    public ResumeEntity convert(ResumeVO vo) {
        if ( vo == null ) {
            return null;
        }

        ResumeEntity resumeEntity = new ResumeEntity();

        resumeEntity.setCreateTime( vo.getCreateTime() );
        resumeEntity.setEducationBackground( vo.getEducationBackground() );
        resumeEntity.setId( vo.getId() );
        resumeEntity.setPersonalSummary( vo.getPersonalSummary() );
        resumeEntity.setSkills( vo.getSkills() );
        resumeEntity.setUpdateTime( vo.getUpdateTime() );
        resumeEntity.setUserId( vo.getUserId() );
        resumeEntity.setWorkExperience( vo.getWorkExperience() );

        return resumeEntity;
    }

    @Override
    public ResumeVO convert(ResumeEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ResumeVO resumeVO = new ResumeVO();

        resumeVO.setCreateTime( entity.getCreateTime() );
        resumeVO.setEducationBackground( entity.getEducationBackground() );
        resumeVO.setId( entity.getId() );
        resumeVO.setPersonalSummary( entity.getPersonalSummary() );
        resumeVO.setSkills( entity.getSkills() );
        resumeVO.setUpdateTime( entity.getUpdateTime() );
        resumeVO.setUserId( entity.getUserId() );
        resumeVO.setWorkExperience( entity.getWorkExperience() );

        return resumeVO;
    }

    @Override
    public List<ResumeVO> convertList(List<ResumeEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<ResumeVO> list1 = new ArrayList<ResumeVO>( list.size() );
        for ( ResumeEntity resumeEntity : list ) {
            list1.add( convert( resumeEntity ) );
        }

        return list1;
    }
}
