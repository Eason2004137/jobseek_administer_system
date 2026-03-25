package net.web.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import net.web.framework.common.page.PageResult;
import net.web.framework.common.utils.Result;
import net.web.web.convert.JobPostingConvert;
import net.web.web.entity.JobPostingEntity;
import net.web.web.service.JobPostingService;
import net.web.web.query.JobPostingQuery;
import net.web.web.vo.JobPostingVO;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
* 招聘职位表
*
*/
@RestController
@RequestMapping("web/jobPosting")
@Tag(name="招聘职位表")
@AllArgsConstructor
public class JobPostingController {
    private final JobPostingService jobPostingService;

    @GetMapping("page")
    @Operation(summary = "分页")
    @PreAuthorize("hasAuthority('web:jobPosting:page')")
    public Result<PageResult<JobPostingVO>> page(@ParameterObject @Valid JobPostingQuery query){
        PageResult<JobPostingVO> page = jobPostingService.page(query);

        return Result.ok(page);
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    @PreAuthorize("hasAuthority('web:jobPosting:info')")
    public Result<JobPostingVO> get(@PathVariable("id") Long id){
        JobPostingEntity entity = jobPostingService.getById(id);

        return Result.ok(JobPostingConvert.INSTANCE.convert(entity));
    }

    @PostMapping
    @Operation(summary = "保存")
    @PreAuthorize("hasAuthority('web:jobPosting:save')")
    public Result<String> save(@RequestBody JobPostingVO vo){
        jobPostingService.save(vo);

        return Result.ok();
    }

    @PutMapping
    @Operation(summary = "修改")
    @PreAuthorize("hasAuthority('web:jobPosting:update')")
    public Result<String> update(@RequestBody @Valid JobPostingVO vo){
        jobPostingService.update(vo);

        return Result.ok();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    @PreAuthorize("hasAuthority('web:jobPosting:delete')")
    public Result<String> delete(@RequestBody List<Long> idList){
        jobPostingService.delete(idList);

        return Result.ok();
    }

    @GetMapping("list")
    public Result<List<JobPostingEntity>> list(){
        List<JobPostingEntity> list = jobPostingService.list();
        return Result.ok(list);
    }

}