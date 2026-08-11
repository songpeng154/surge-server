package com.surge.server.modules.system.service.dict;

import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.redis.constant.RedisConstant;
import com.surge.server.infra.redis.utils.RedisCacheTemplate;
import com.surge.server.modules.system.constant.SysCacheKey;
import com.surge.server.modules.system.model.entity.DictItem;
import com.surge.server.modules.system.entity.dto.DictItemSaveDto;
import com.surge.server.modules.system.entity.dto.DictItemSummaryView;
import com.surge.server.modules.system.entity.dto.DictItemDetailView;
import com.surge.server.modules.system.enums.SystemCode;
import com.surge.server.modules.system.repository.DictItemRepository;
import lombok.RequiredArgsConstructor;
import org.babyfish.jimmer.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DictItemServiceImpl implements DictItemService {
    private final DictItemRepository dictItemRepository;
    private final RedisCacheTemplate redisCacheTemplate;
    
    /**
     * 获取字典项列表
     *
     * @param specification 查询条件
     * @return 字典项列表
     */
    @Override
    public List<DictItemSummaryView> getListBySpec(Specification<DictItem> specification) {
        return dictItemRepository.findListBySpec(specification, DictItemSummaryView.class);
    }
    
    /**
     * 根据字典编码获取字典项列表
     *
     * @param dictCode 字典编码
     * @return 字典项列表
     */
    @Override
    public List<DictItemSummaryView> getListByDictCode(String dictCode) {
        return dictItemRepository.findListByDictCode(dictCode, DictItemSummaryView.class);
    }
    
    /**
     * 批量获取字典项 (按字典编码分组)
     *
     * @param codes 字典编码列表
     * @return 字典项分组 Map：Key 为字典编码，Value 为对应的字典项列表
     */
    @Override
    public Map<String, List<DictItemSummaryView>> getGroupedDictItemsByCodes(List<String> codes) {
        List<DictItemSummaryView> list = dictItemRepository.findListByDictCodes(codes, DictItemSummaryView.class);
        return list.stream()
                .collect(Collectors.groupingBy(DictItemSummaryView::getDictCode));
    }
    
    /**
     * 根据字典编码和字典值批量查询 label 映射。
     *
     * @param dictCodeValuesMap 字典编码 → 字典值集合 的精确映射
     * @return dictCode → value → label
     */
    @Override
    public Map<String, Map<String, String>> getLabelMapByCodes(
            Map<String, java.util.Collection<String>> dictCodeValuesMap
    ) {
        List<String> dictCodes = new ArrayList<>(dictCodeValuesMap.keySet());
        
        // 查询由于有 group 的机制，直接缓存整套字典（比如所有的性别：1男 2女）
        return redisCacheTemplate.hashBatchGetOrLoad(
                SysCacheKey.DICT_GROUP,
                dictCodes,
                missingCodes -> {
                    // 查询缺失 dictCode 下全部的子字典项
                    List<DictItemSummaryView> list = dictItemRepository.findListByDictCodes(missingCodes, DictItemSummaryView.class);
                    
                    Map<String, Map<String, String>> result = new HashMap<>();
                    
                    for (DictItemSummaryView view : list) {
                        Map<String, String> map = result.computeIfAbsent(view.getDictCode(), k -> new HashMap<>());
                        
                        map.put(view.getValue(), view.getLabel());
                    }
                    
                    return result;
                },
                RedisConstant.TTL_1H
        );
    }
    
    /**
     * 根据字典项 ID 获取字典项详情
     *
     * @param id 字典项 ID
     * @return 字典项详情
     */
    @Override
    public DictItemDetailView getDetailById(Long id) {
        DictItemDetailView dictItem = dictItemRepository.findById(id, DictItemDetailView.class);
        if (dictItem == null)
            throw new BusinessException(SystemCode.DICT_ITEM_NOT_FOUND);
        return dictItem;
    }
    
    
    /**
     * 创建字典项
     *
     * @param dto 字典项创建参数
     * @return 创建的字典项
     */
    @Override
    @Transactional
    public long create(DictItemSaveDto dto) {
        DictItem entity = dictItemRepository
                .insertAndCheckAssociations(dto)
                .getModifiedEntity();
        long id = entity.id();
        clearDictCache(entity.dict().code());
        return id;
    }
    
    /**
     * 更新字典项
     *
     * @param id  字典项 ID
     * @param dto 字典项更新参数
     */
    @Override
    @Transactional
    public void update(long id, DictItemSaveDto dto) {
        ensureDictItemExist(id);
        
        DictItem entity = dictItemRepository
                .updateAndCheckAssociations(dto.toEntityById(id))
                .getModifiedEntity();
        
        clearDictCache(entity.dict().code());
    }
    
    /**
     * 根据字典项 ID 删除字典项
     *
     * @param id 字典项 ID
     */
    @Override
    public void deleteById(Long id) {
        DictItemDetailView view = getDetailById(id);
        String dictCode = view.getDict().getCode();
        dictItemRepository.deleteById(id);
        clearDictCache(dictCode);
    }
    
    /**
     * 根据字典项 ID 确保字典项存在，如果不存在则抛出异常
     *
     * @param id 字典项 ID
     */
    @Override
    public void ensureDictItemExist(Long id) {
        boolean b = dictItemRepository.validateDictItemExists(id);
        if (!b)
            throw new BusinessException(SystemCode.DICT_ITEM_NOT_FOUND);
    }
    
    /**
     * 根据字典 ID, 清理对应整个字典组的缓存
     */
    private void clearDictCache(String dictCode) {
        redisCacheTemplate.hashDelete(SysCacheKey.DICT_GROUP, dictCode);
    }
}
