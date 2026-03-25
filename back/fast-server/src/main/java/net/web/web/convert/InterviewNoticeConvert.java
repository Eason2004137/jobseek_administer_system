package net.web.web.convert;

import net.web.web.entity.InterviewNoticeEntity;
import net.web.web.vo.InterviewNoticeVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
* 面试通知表
*
*/
@Mapper
public interface InterviewNoticeConvert {
    InterviewNoticeConvert INSTANCE = Mappers.getMapper(InterviewNoticeConvert.class);

    InterviewNoticeEntity convert(InterviewNoticeVO vo);

    InterviewNoticeVO convert(InterviewNoticeEntity entity);

    List<InterviewNoticeVO> convertList(List<InterviewNoticeEntity> list);

}