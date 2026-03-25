package net.web.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import net.web.framework.common.page.PageResult;
import net.web.framework.common.utils.Result;
import net.web.web.convert.JobApplicationConvert;
import net.web.web.entity.JobApplicationEntity;
import net.web.web.service.JobApplicationService;
import net.web.web.query.JobApplicationQuery;
import net.web.web.vo.JobApplicationVO;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
* 职位投递记录表
*
*/
@RestController
@RequestMapping("web/jobApplication")
@Tag(name="职位投递记录表")
@AllArgsConstructor
public class JobApplicationController {
    private final JobApplicationService jobApplicationService;

    @GetMapping("page")
    @Operation(summary = "分页")
    @PreAuthorize("hasAuthority('web:jobApplication:page')")
    public Result<PageResult<JobApplicationVO>> page(@ParameterObject @Valid JobApplicationQuery query){
        PageResult<JobApplicationVO> page = jobApplicationService.page(query);

        return Result.ok(page);
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    @PreAuthorize("hasAuthority('web:jobApplication:info')")
    public Result<JobApplicationVO> get(@PathVariable("id") Long id){
        JobApplicationEntity entity = jobApplicationService.getById(id);

        return Result.ok(JobApplicationConvert.INSTANCE.convert(entity));
    }

    @PostMapping
    @Operation(summary = "保存")
    @PreAuthorize("hasAuthority('web:jobApplication:save')")
    public Result<String> save(@RequestBody JobApplicationVO vo){
        jobApplicationService.save(vo);

        return Result.ok();
    }

    @PutMapping
    @Operation(summary = "修改")
    @PreAuthorize("hasAuthority('web:jobApplication:update')")
    public Result<String> update(@RequestBody @Valid JobApplicationVO vo){
        jobApplicationService.update(vo);

        return Result.ok();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    @PreAuthorize("hasAuthority('web:jobApplication:delete')")
    public Result<String> delete(@RequestBody List<Long> idList){
        jobApplicationService.delete(idList);

        return Result.ok();
    }

    @GetMapping("list")
    public Result<List<JobApplicationEntity>> list(){
        List<JobApplicationEntity> list = jobApplicationService.list();
        return Result.ok(list);
    }

}