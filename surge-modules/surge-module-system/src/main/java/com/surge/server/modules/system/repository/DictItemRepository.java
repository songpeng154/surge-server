package com.surge.server.modules.system.repository;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.repository.BaseRepository;
import com.surge.server.modules.system.model.entity.DictItem;
import com.surge.server.modules.system.model.entity.DictItemTable;
import com.surge.server.modules.system.model.entity.Tables;
import org.babyfish.jimmer.View;
import org.babyfish.jimmer.sql.JSqlClient;
import org.babyfish.jimmer.sql.ast.Predicate;
import org.babyfish.jimmer.sql.ast.tuple.Tuple3;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class DictItemRepository extends BaseRepository<DictItem> {
    private final DictItemTable table = Tables.DICT_ITEM_TABLE;
    
    public DictItemRepository(JSqlClient sql) {
        super(sql, DictItem.class, Tables.DICT_ITEM_TABLE);
    }
    
    /**
     * 根据字典编码获取字典项列表
     *
     * @param dictCode 字典编码
     * @param viewType 视图类型
     * @param <V>      视图类型
     * @return 字典项列表
     */
    public <V extends View<DictItem>> List<V> findListByDictCode(String dictCode, Class<V> viewType) {
        return sql.createQuery(table)
                .where(table.dict().code().eq(dictCode))
                .where(table.status().eq(CommonStatus.ENABLED))
                .select(table.fetch(viewType))
                .execute();
    }
    
    /**
     * 根据字典编码列表获取字典项列表
     *
     * @param dictCodeList 字典编码列表
     * @param viewType     视图类型
     * @param <V>          视图类型
     * @return 字典项列表
     */
    public <V extends View<DictItem>> List<V> findListByDictCodes(List<String> dictCodeList, Class<V> viewType) {
        return sql.createQuery(table)
                .where(table.dict().code().in(dictCodeList))
                .where(table.status().eq(CommonStatus.ENABLED))
                .select(table.fetch(viewType))
                .execute();
    }
    
    /**
     * 根据字典编码和字典值批量查询 label 映射。
     * <p>
     * 使用精确的 Map 匹配，避免只传两个 Collection 带来的笛卡尔积“超集查询”问题。
     *
     * @param dictCodeValuesMap 字典编码 → 字典值集合 的映射
     * @return dictCode → value → label
     */
    public Map<String, Map<String, String>> selectLabelMapByCodes(Map<String, Collection<String>> dictCodeValuesMap) {
        Predicate[] predicates = dictCodeValuesMap.entrySet().stream()
                .map(e -> Predicate.and(
                        table.dict().code().eq(e.getKey()),
                        table.value().in(e.getValue())
                ))
                .toArray(Predicate[]::new);
        
        if (predicates.length == 0) return Map.of();
        
        return sql.createQuery(table)
                .where(Predicate.or(predicates))
                .where(table.status().eq(CommonStatus.ENABLED))
                .select(table.dict().code(), table.value(), table.label())
                .execute()
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Tuple3::get_1,
                                Collectors.toMap(Tuple3::get_2, Tuple3::get_3)
                        )
                );
    }
    
    /**
     * 根据字典项 ID 获取父级字典 Code
     *
     * @param id 字典项 ID
     * @return 父级字典 Code
     */
    public String findDictCodeById(long id) {
        return sql.createQuery(table)
                .where(table.id().eq(id))
                .select(table.dict().code())
                .fetchOne();
    }
    
    /**
     * 验证字典项是否存在
     *
     * @param id 字典项 id
     * @return 存在 true 不存在 false
     */
    public boolean validateDictItemExists(long id) {
        return existsBy(table.id(), id);
    }
}
