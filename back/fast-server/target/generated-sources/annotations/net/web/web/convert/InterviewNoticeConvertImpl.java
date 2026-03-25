package net.web.web.convert;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import net.web.web.entity.InterviewNoticeEntity;
import net.web.web.vo.InterviewNoticeVO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T23:59:56+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class InterviewNoticeConvertImpl implements InterviewNoticeConvert {

    @Override
    public InterviewNoticeEntity convert(InterviewNoticeVO vo) {
        if ( vo == null ) {
            return null;
        }

        InterviewNoticeEntity interviewNoticeEntity = new InterviewNoticeEntity();

        interviewNoticeEntity.setApplicationId( vo.getApplicationId() );
        interviewNoticeEntity.setCreateTime( vo.getCreateTime() );
        interviewNoticeEntity.setId( vo.getId() );
        interviewNoticeEntity.setInterviewLocation( vo.getInterviewLocation() );
        interviewNoticeEntity.setInterviewTime( vo.getInterviewTime() );
        interviewNoticeEntity.setInterviewerContact( vo.getInterviewerContact() );
        interviewNoticeEntity.setInterviewerName( vo.getInterviewerName() );
        interviewNoticeEntity.setNoticeContent( vo.getNoticeContent() );
        interviewNoticeEntity.setNoticeStatus( vo.getNoticeStatus() );

        return interviewNoticeEntity;
    }

    @Override
    public InterviewNoticeVO convert(InterviewNoticeEntity entity) {
        if ( entity == null ) {
            return null;
        }

        InterviewNoticeVO interviewNoticeVO = new InterviewNoticeVO();

        interviewNoticeVO.setApplicationId( entity.getApplicationId() );
        interviewNoticeVO.setCreateTime( entity.getCreateTime() );
        interviewNoticeVO.setId( entity.getId() );
        interviewNoticeVO.setInterviewLocation( entity.getInterviewLocation() );
        interviewNoticeVO.setInterviewTime( entity.getInterviewTime() );
        interviewNoticeVO.setInterviewerContact( entity.getInterviewerContact() );
        interviewNoticeVO.setInterviewerName( entity.getInterviewerName() );
        interviewNoticeVO.setNoticeContent( entity.getNoticeContent() );
        interviewNoticeVO.setNoticeStatus( entity.getNoticeStatus() );

        return interviewNoticeVO;
    }

    @Override
    public List<InterviewNoticeVO> convertList(List<InterviewNoticeEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<InterviewNoticeVO> list1 = new ArrayList<InterviewNoticeVO>( list.size() );
        for ( InterviewNoticeEntity interviewNoticeEntity : list ) {
            list1.add( convert( interviewNoticeEntity ) );
        }

        return list1;
    }
}
