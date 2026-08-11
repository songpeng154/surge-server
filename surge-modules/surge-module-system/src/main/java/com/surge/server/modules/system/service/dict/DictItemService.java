package com.surge.server.modules.system.service.dict;

import com.surge.server.modules.system.model.entity.DictItem;
import com.surge.server.modules.system.entity.dto.DictItemSaveDto;
import com.surge.server.modules.system.entity.dto.DictItemSummaryView;
import com.surge.server.modules.system.entity.dto.DictItemDetailView;
import org.babyfish.jimmer.Specification;

import java.util.List;
import java.util.Map;

public interface DictItemService {
    /**
     * 根据条件获取字典项列表
     *
     * @param specification 查询条件
     * @return 字典项列表
     */
    List<DictItemSummaryView> getListBySpec(Specification<DictItem> specification);
    
    /**
     * 根据字典编码获取字典项列表
     *
     * @param dictCode 字典编码
     * @return 字典项列表
     */
    List<DictItemSummaryView> getListByDictCode(String dictCode);
    
    /**
     * 按字典代码分组字典项
     *
     * @param codes 字典编码列表
     * @return 字典项分组 Map：Key 为字典编码，Value 为对应的字典项列表
     */
    Map<String, List<DictItemSummaryView>> getGroupedDictItemsByCodes(List<String> codes);
    
    /**
     * 根据字典编码和字典值批量查询 label 映射。
     *
     * @param dictCodeValuesMap 字典编码 → 字典值集合 的精确映射
     * @return dictCode → value → label
     */
    Map<String, Map<String, String>> getLabelMapByCodes(Map<String, java.util.Collection<String>> dictCodeValuesMap);
    
    
    /**
     * 根据字典项 ID 获取字典项详情
     *
     * @param id 字典项 ID
     * @return 字典项详情
     */
    DictItemDetailView getDetailById(Long id);
    
    /**
     * 创建字典项
     *
     * @param dto 字典项创建参数
     */
    long create(DictItemSaveDto dto);
    
    /**
     * 更新字典项
     *
     * @param id  字典项 ID
     * @param dto 字典项更新参数
     */
    void update(long id, DictItemSaveDto dto);
    
    /**
     * 根据字典项 ID 删除字典项
     *
     * @param id 字典项 ID
     */
    void deleteById(Long id);
    
    /**
     * 根据字典项 ID 确保字典项存在，如果不存在则抛出异常
     *
     * @param id 字典项 ID
     */
    void ensureDictItemExist(Long id);
}
