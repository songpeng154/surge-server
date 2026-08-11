package com.surge.server.modules.system.controller;

import com.surge.server.common.entity.R;
import com.surge.server.modules.system.entity.dto.DictItemSaveDto;
import com.surge.server.modules.system.entity.dto.DictItemSummaryView;
import com.surge.server.modules.system.entity.dto.DictItemSpec;
import com.surge.server.modules.system.service.dict.DictItemService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 字典项相关接口
 */
@RestController
@RequestMapping("/system/dict-item")
@RequiredArgsConstructor
@Validated
public class DictItemController {
    private final DictItemService dictItemService;
    
    /**
     * 获取字典项列表
     *
     * @param spec 字典项查询条件
     * @return 字典项列表
     */
    @GetMapping
    public R<List<DictItemSummaryView>> getList(@Valid DictItemSpec spec) {
        return R.success(dictItemService.getListBySpec(spec));
    }
    
    /**
     * 根据字典代码获取字典项列表
     *
     * @param code 字典项查询条件
     * @return 字典项列表
     */
    @GetMapping("/code/{code}")
    public R<List<DictItemSummaryView>> getListByCode(@NonNull @PathVariable String code) {
        return R.success(dictItemService.getListByDictCode(code));
    }
    
    
    /**
     * 批量获取字典项 (按编码分组)
     *
     * @param codes 字典代码列表
     * @return 字典项分组 Map：Key 为字典编码，Value 为对应的字典项列表
     */
    @GetMapping("/grouped")
    public R<Map<String, List<DictItemSummaryView>>> getGroupedDictItemsByCodes(@NotEmpty @RequestParam List<String> codes) {
        return R.success(dictItemService.getGroupedDictItemsByCodes(codes));
    }
    
    /**
     * 创建字典项
     *
     * @param dto 字典创建参数
     * @return 字典项 id
     */
    @PostMapping
    public R<Long> create(@Valid @RequestBody DictItemSaveDto dto) {
        return R.success(dictItemService.create(dto));
    }
    
    /**
     * 更新字典项
     *
     * @param id  字典项 id
     * @param dto 字典更新参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public R<Void> updateDict(@PathVariable @NotNull long id, @Valid @RequestBody DictItemSaveDto dto) {
        dictItemService.update(id, dto);
        return R.success();
    }
    
    /**
     * 删除字典项
     *
     * @param id 字典项 id
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public R<Void> deleteById(@PathVariable @NotNull Long id) {
        dictItemService.deleteById(id);
        return R.success();
    }
}