package net.web.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import net.web.framework.common.page.PageResult;
import net.web.framework.common.utils.Result;
import net.web.web.convert.CompanyProfileConvert;
import net.web.web.entity.CompanyProfileEntity;
import net.web.web.service.CompanyProfileService;
import net.web.web.query.CompanyProfileQuery;
import net.web.web.vo.CompanyProfileVO;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
* 企业信息表
*
*/
@RestController
@RequestMapping("web/companyProfile")
@Tag(name="企业信息表")
@AllArgsConstructor
public class CompanyProfileController {
    private final CompanyProfileService companyProfileService;

    @GetMapping("page")
    @Operation(summary = "分页")
    @PreAuthorize("hasAuthority('web:companyProfile:page')")
    public Result<PageResult<CompanyProfileVO>> page(@ParameterObject @Valid CompanyProfileQuery query){
        PageResult<CompanyProfileVO> page = companyProfileService.page(query);

        return Result.ok(page);
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    @PreAuthorize("hasAuthority('web:companyProfile:info')")
    public Result<CompanyProfileVO> get(@PathVariable("id") Long id){
        CompanyProfileEntity entity = companyProfileService.getById(id);

        return Result.ok(CompanyProfileConvert.INSTANCE.convert(entity));
    }

    @PostMapping
    @Operation(summary = "保存")
    @PreAuthorize("hasAuthority('web:companyProfile:save')")
    public Result<String> save(@RequestBody CompanyProfileVO vo){
        companyProfileService.save(vo);

        return Result.ok();
    }

    @PutMapping
    @Operation(summary = "修改")
    @PreAuthorize("hasAuthority('web:companyProfile:update')")
    public Result<String> update(@RequestBody @Valid CompanyProfileVO vo){
        companyProfileService.update(vo);

        return Result.ok();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    @PreAuthorize("hasAuthority('web:companyProfile:delete')")
    public Result<String> delete(@RequestBody List<Long> idList){
        companyProfileService.delete(idList);

        return Result.ok();
    }

    @GetMapping("list")
    public Result<List<CompanyProfileEntity>> list(){
        List<CompanyProfileEntity> list = companyProfileService.list();
        return Result.ok(list);
    }

}