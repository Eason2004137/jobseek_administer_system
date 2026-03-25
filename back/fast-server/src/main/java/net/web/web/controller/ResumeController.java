package net.web.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import net.web.framework.common.page.PageResult;
import net.web.framework.common.utils.Result;
import net.web.web.convert.ResumeConvert;
import net.web.web.entity.ResumeEntity;
import net.web.web.service.ResumeService;
import net.web.web.query.ResumeQuery;
import net.web.web.vo.ResumeVO;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
* 求职者简历表
*
*/
@RestController
@RequestMapping("web/resume")
@Tag(name="求职者简历表")
@AllArgsConstructor
public class ResumeController {
    private final ResumeService resumeService;

    @GetMapping("page")
    @Operation(summary = "分页")
    @PreAuthorize("hasAuthority('web:resume:page')")
    public Result<PageResult<ResumeVO>> page(@ParameterObject @Valid ResumeQuery query){
        PageResult<ResumeVO> page = resumeService.page(query);

        return Result.ok(page);
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    @PreAuthorize("hasAuthority('web:resume:info')")
    public Result<ResumeVO> get(@PathVariable("id") Long id){
        ResumeEntity entity = resumeService.getById(id);

        return Result.ok(ResumeConvert.INSTANCE.convert(entity));
    }

    @PostMapping
    @Operation(summary = "保存")
    @PreAuthorize("hasAuthority('web:resume:save')")
    public Result<String> save(@RequestBody ResumeVO vo){
        resumeService.save(vo);

        return Result.ok();
    }

    @PutMapping
    @Operation(summary = "修改")
    @PreAuthorize("hasAuthority('web:resume:update')")
    public Result<String> update(@RequestBody @Valid ResumeVO vo){
        resumeService.update(vo);

        return Result.ok();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    @PreAuthorize("hasAuthority('web:resume:delete')")
    public Result<String> delete(@RequestBody List<Long> idList){
        resumeService.delete(idList);

        return Result.ok();
    }

    @GetMapping("list")
    public Result<List<ResumeEntity>> list(){
        List<ResumeEntity> list = resumeService.list();
        return Result.ok(list);
    }

}