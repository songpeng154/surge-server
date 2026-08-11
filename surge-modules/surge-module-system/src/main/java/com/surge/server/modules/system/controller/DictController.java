package com.surge.server.modules.system.controller;

import com.surge.server.common.entity.R;
import com.surge.server.infra.orm.entity.PageParam;
import com.surge.server.infra.orm.entity.PageResult;
import com.surge.server.modules.system.entity.dto.DictSaveDto;
import com.surge.server.modules.system.entity.dto.DictSummaryView;
import com.surge.server.modules.system.entity.dto.DictSpec;
import com.surge.server.modules.system.entity.dto.DictDetailView;
import com.surge.server.modules.system.service.dict.DictService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 字典相关接口
 */
@RestController
@RequestMapping("/system/dict")
@RequiredArgsConstructor
@Validated
public class DictController {
    private final DictService dictService;
    
    /**
     * 获取全部字典
     *
     * @param dictSpec 查询参数
     * @param sorts    排序字段
     * @return 字典列表
     */
    @GetMapping
    public R<List<DictSummaryView>> getDictList(DictSpec dictSpec, @RequestParam(required = false) String sorts) {
        return R.success(dictService.getListBySpec(dictSpec, sorts));
    }
    
    /**
     * 获取字典分页列表
     *
     * @param pageParam 分页参数
     * @param dictSpec  查询参数
     * @param sorts     排序字段
     * @return 字典列表
     */
    @GetMapping("/page")
    public R<PageResult<DictSummaryView>> getDictPageList(
            PageParam pageParam,
            DictSpec dictSpec,
            @RequestParam(required = false) String sorts
    ) {
        return R.success(dictService.getPageListBySpec(pageParam, dictSpec, sorts));
    }
    
    /**
     * 获取字典详情
     *
     * @param id 字典 id
     * @return 字典详情
     */
    @GetMapping("/{id}")
    public R<DictDetailView> getDictDetail(@PathVariable @NotNull Long id) {
        return R.success(dictService.getDetailById(id));
    }
    
    /**
     * 创建字典
     *
     * @param dictSaveDto 字典创建参数
     * @return 字典 id
     */
    @PostMapping
    public R<Long> createDict(@Valid @RequestBody DictSaveDto dictSaveDto) {
        return R.success(dictService.create(dictSaveDto));
    }
    
    /**
     * 更新字典
     *
     * @param id          字典 id
     * @param dictSaveDto 字典更新参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public R<Void> updateDict(@PathVariable @NotNull long id, @Valid @RequestBody DictSaveDto dictSaveDto) {
        dictService.update(id, dictSaveDto);
        return R.success();
    }
    
    /**
     * 删除字典
     *
     * @param id 字典 id
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public R<Void> deleteById(@NotNull Long id) {
        dictService.deleteById(id);
        return R.success();
    }
}