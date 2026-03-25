package net.web.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import net.web.framework.common.page.PageResult;
import net.web.framework.common.utils.Result;
import net.web.web.convert.InterviewNoticeConvert;
import net.web.web.entity.InterviewNoticeEntity;
import net.web.web.service.InterviewNoticeService;
import net.web.web.query.InterviewNoticeQuery;
import net.web.web.vo.InterviewNoticeVO;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
* 面试通知表
*
*/
@RestController
@RequestMapping("web/interviewNotice")
@Tag(name="面试通知表")
@AllArgsConstructor
public class InterviewNoticeController {
    private final InterviewNoticeService interviewNoticeService;

    @GetMapping("page")
    @Operation(summary = "分页")
    @PreAuthorize("hasAuthority('web:interviewNotice:page')")
    public Result<PageResult<InterviewNoticeVO>> page(@ParameterObject @Valid InterviewNoticeQuery query){
        PageResult<InterviewNoticeVO> page = interviewNoticeService.page(query);

        return Result.ok(page);
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    @PreAuthorize("hasAuthority('web:interviewNotice:info')")
    public Result<InterviewNoticeVO> get(@PathVariable("id") Long id){
        InterviewNoticeEntity entity = interviewNoticeService.getById(id);

        return Result.ok(InterviewNoticeConvert.INSTANCE.convert(entity));
    }

    @PostMapping
    @Operation(summary = "保存")
    @PreAuthorize("hasAuthority('web:interviewNotice:save')")
    public Result<String> save(@RequestBody InterviewNoticeVO vo){
        interviewNoticeService.save(vo);

        return Result.ok();
    }

    @PutMapping
    @Operation(summary = "修改")
    @PreAuthorize("hasAuthority('web:interviewNotice:update')")
    public Result<String> update(@RequestBody @Valid InterviewNoticeVO vo){
        interviewNoticeService.update(vo);

        return Result.ok();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    @PreAuthorize("hasAuthority('web:interviewNotice:delete')")
    public Result<String> delete(@RequestBody List<Long> idList){
        interviewNoticeService.delete(idList);

        return Result.ok();
    }

    @GetMapping("list")
    public Result<List<InterviewNoticeEntity>> list(){
        List<InterviewNoticeEntity> list = interviewNoticeService.list();
        return Result.ok(list);
    }

}