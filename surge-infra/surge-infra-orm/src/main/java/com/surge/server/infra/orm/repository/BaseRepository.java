package com.surge.server.infra.orm.repository;

import com.surge.server.infra.orm.entity.PageParam;
import com.surge.server.infra.orm.entity.PageResult;
import lombok.RequiredArgsConstructor;
import org.babyfish.jimmer.Input;
import org.babyfish.jimmer.Page;
import org.babyfish.jimmer.Specification;
import org.babyfish.jimmer.View;
import org.babyfish.jimmer.meta.TypedProp;
import org.babyfish.jimmer.sql.JSqlClient;
import org.babyfish.jimmer.sql.ast.Expression;
import org.babyfish.jimmer.sql.ast.Predicate;
import org.babyfish.jimmer.sql.ast.PropExpression;
import org.babyfish.jimmer.sql.ast.mutation.*;
import org.babyfish.jimmer.sql.ast.query.Order;
import org.babyfish.jimmer.sql.ast.table.spi.TableProxy;

import java.util.List;

@RequiredArgsConstructor
public abstract class BaseRepository<T> {
    protected final JSqlClient sql;
    protected final Class<T> entityType;
    protected final TableProxy<T> table;
    
    /**
     * 根据 ID 获取实体视图
     *
     * @param id        ID
     * @param viewClass 视图类型
     * @param <V>       视图类型
     * @return 实体视图
     */
    public <V extends View<T>> V findById(Object id, Class<V> viewClass) {
        return sql.findById(viewClass, id);
    }
    
    /**
     * 根据 ID 获取实体视图
     *
     * @param id        ID
     * @return 实体视图
     */
    public T findById(Object id) {
        return sql.createQuery(table)
                .where(table.getId().eq(id))
                .select(table)
                .fetchOneOrNull();
    }
    
    /**
     * 根据条件查询单个实体
     *
     * @param condition 查询条件
     * @return 实体，不存在返回 null
     */
    public T findByCondition(Predicate condition) {
        return sql.createQuery(table)
                .where(condition)
                .select(table)
                .fetchOneOrNull();
    }
    
    /**
     * 根据条件查询单个实体
     *
     * @param condition 查询条件
     * @param viewClass 视图类型
     * @return 实体视图，不存在返回 null
     */
    public <V extends View<T>> V findByCondition(Predicate condition,Class<V> viewClass) {
        return sql.createQuery(table)
                .where(condition)
                .select(table.fetch(viewClass))
                .fetchOneOrNull();
    }
    
    /**
     * 根据条件查询列表
     *
     * @param specification 查询条件
     * @param sorts         排序字段
     * @param viewType      视图类型
     * @return 列表
     */
    public <V extends View<T>> List<V> findListBySpec(
            Specification<T> specification,
            String sorts,
            Class<V> viewType
    ) {
        return sql.createQuery(table)
                .orderByIf(sorts != null, sorts != null ? Order.makeOrders(table, sorts) : null)
                .where(specification)
                .select(table.fetch(viewType))
                .execute();
    }
    
    /**
     * 根据条件查询列表
     *
     * @param specification 查询条件
     * @param viewType      视图类型
     * @return 列表
     */
    public <V extends View<T>> List<V> findListBySpec(
            Specification<T> specification,
            Class<V> viewType
    ) {
        return findListBySpec(specification, null, viewType);
    }
    
    /**
     * 根据条件查询分页列表
     *
     * @param pageParam     分页参数
     * @param specification 查询条件
     * @param sorts         排序字段
     * @param viewType      视图类型
     * @return 分页列表
     */
    public <V extends View<T>> PageResult<V> findPageListBySpec(
            PageParam pageParam,
            Specification<T> specification,
            String sorts,
            Class<V> viewType
    ) {
        
        Page<V> viewPage = sql.createQuery(table)
                .orderByIf(sorts != null, sorts != null ? Order.makeOrders(table, sorts) : null)
                .where(specification)
                .select(table.fetch(viewType))
                .fetchPage(pageParam.getRawPageNo(), pageParam.getPageSize());
        return PageResult.of(viewPage);
    }
    
    /**
     * 根据条件查询分页列表
     *
     * @param pageParam     分页参数
     * @param specification 查询条件
     * @param viewType      视图类型
     * @return 分页列表
     */
    public <V extends View<T>> PageResult<V> findPageListBySpec(
            PageParam pageParam,
            Specification<T> specification,
            Class<V> viewType
    ) {
        return findPageListBySpec(pageParam, specification, null, viewType);
    }
    
    /**
     * 查询全量列表（无条件）
     *
     * @param viewType 视图类型
     * @param <V>      视图类型
     * @return 列表
     */
    public <V extends View<T>> List<V> findAll(Class<V> viewType) {
        return sql.createQuery(table)
                .select(table.fetch(viewType))
                .execute();
    }
    
    /**
     * 查询树形结构（根据 parentId 为 null 获取顶层节点，配合递归 DTO 自动展开子节点）
     *
     * @param parentIdProp parentId 属性表达式
     * @param viewType     递归视图类型
     * @param <V>          视图类型
     * @return 树形结构列表
     */
    public <V extends View<T>> List<V> findTree(
            PropExpression<Long> parentIdProp,
            Class<V> viewType
    ) {
        return sql.createQuery(table)
                .where(parentIdProp.isNull())
                .select(table.fetch(viewType))
                .execute();
    }
    
    /**
     * 保存数据
     *
     * @param entity 实体
     * @param mode   保存模式
     * @return 保存结果
     */
    public SimpleSaveResult<T> save(T entity, SaveMode mode) {
        return sql.saveCommand(entity).setMode(mode).execute();
    }
    
    /**
     * 保存数据
     *
     * @param input 实体
     * @param mode  保存模式
     * @return 保存结果
     */
    public SimpleSaveResult<T> save(Input<T> input, SaveMode mode) {
        return save(input.toEntity(), mode);
    }
    
    /**
     * 保存数据
     *
     * @param entity 实体
     * @param mode   保存模式
     * @return 保存结果
     */
    public SimpleSaveResult<T> save(T entity, SaveMode mode, AssociatedSaveMode associatedMode) {
        return sql.saveCommand(entity).setMode(mode).setAssociatedModeAll(associatedMode).execute();
    }
    
    /**
     * 保存数据
     *
     * @param input 实体
     * @param mode  保存模式
     * @return 保存结果
     */
    public SimpleSaveResult<T> save(Input<T> input, SaveMode mode, AssociatedSaveMode associatedMode) {
        return save(input.toEntity(), mode, associatedMode);
    }
    
    /**
     * 插入数据
     *
     * @param input 实体
     * @return 保存结果
     */
    public SimpleSaveResult<T> insert(Input<T> input) {
        return save(input, SaveMode.INSERT_ONLY);
    }
    
    /**
     * 插入数据
     *
     * @param input          实体
     * @param associatedMode 关联保存模式
     * @return 保存结果
     */
    public SimpleSaveResult<T> insert(Input<T> input, AssociatedSaveMode associatedMode) {
        return save(input, SaveMode.INSERT_ONLY, associatedMode);
    }
    
    /**
     * 保存数据
     *
     * @param saveMode 保存模式
     * @param entity   实体
     * @param props    关联属性
     * @return 保存结果
     */
    private SimpleSaveResult<T> doSaveAndCheckAssociations(
            SaveMode saveMode,
            T entity,
            TypedProp.Association<?, ?>... props
    ) {
        SimpleEntitySaveCommand<T> saveCommand = sql
                .saveCommand(entity)
                .setMode(saveMode);
        for (TypedProp.Association<?, ?> prop : props) {
            saveCommand = saveCommand.setAutoIdOnlyTargetChecking(prop);
        }
        return saveCommand
                .execute();
    }
    
    /**
     * 保存数据
     *
     * @param saveMode 保存模式
     * @param entity   实体
     * @return 保存结果
     */
    private SimpleSaveResult<T> doSaveAndCheckAssociations(
            SaveMode saveMode,
            T entity
    ) {
        return sql
                .saveCommand(entity)
                .setMode(saveMode)
                .setAutoIdOnlyTargetCheckingAll()
                .execute();
    }
    
    /**
     * 插入数据，并且检查关联数据是否存在，如果不存在则抛出异常
     * <br>
     * 在 service 层调用时建议搭配 @Transactional 注解使用
     *
     * @param input 实体
     * @param props 关联属性
     * @return 保存结果
     */
    public SimpleSaveResult<T> insertAndCheckAssociations(T input, TypedProp.Association<?, ?>... props) {
        return doSaveAndCheckAssociations(SaveMode.INSERT_ONLY, input, props);
    }
    
    /**
     * 插入数据，并且检查关联数据是否存在，如果不存在则抛出异常
     * <br>
     * 在 service 层调用时建议搭配 @Transactional 注解使用
     *
     * @param input 实体
     * @param props 关联属性
     * @return 保存结果
     */
    public SimpleSaveResult<T> insertAndCheckAssociations(Input<T> input, TypedProp.Association<?, ?>... props) {
        return insertAndCheckAssociations(input.toEntity(), props);
    }
    
    
    /**
     * 插入数据，并且检查所有关联数据是否存在，如果不存在则抛出异常
     * <br>
     * 在 service 层调用时建议搭配 <code>@Transactional</code> 注解使用
     *
     * @param entity 实体
     * @return 保存结果
     */
    public SimpleSaveResult<T> insertAndCheckAssociations(T entity) {
        return doSaveAndCheckAssociations(SaveMode.INSERT_ONLY, entity);
    }
    
    /**
     * 插入数据，并且检查所有关联数据是否存在，如果不存在则抛出异常
     * <br>
     * 在 service 层调用时建议搭配 <code>@Transactional</code> 注解使用
     *
     * @param input 实体
     * @return 保存结果
     */
    public SimpleSaveResult<T> insertAndCheckAssociations(Input<T> input) {
        return insertAndCheckAssociations(input.toEntity());
    }
    
    
    /**
     * 更新数据
     *
     * @param input 实体
     * @return 保存结果
     */
    public SimpleSaveResult<T> update(Input<T> input) {
        return sql.saveCommand(input).setMode(SaveMode.UPDATE_ONLY).execute();
    }
    
    /**
     * 更新数据
     *
     * @param entity 实体
     * @return 保存结果
     */
    public SimpleSaveResult<T> update(T entity) {
        return save(entity, SaveMode.UPDATE_ONLY);
    }
    
    /**
     * 更新数据
     *
     * @param input          实体
     * @param associatedMode 关联保存模式
     * @return 保存结果
     */
    public SimpleSaveResult<T> update(Input<T> input, AssociatedSaveMode associatedMode) {
        return save(input, SaveMode.UPDATE_ONLY, associatedMode);
    }
    
    /**
     * 更新数据，并且检查关联数据是否存在，如果不存在则抛出异常
     * <br>
     * 在 service 层调用时建议搭配 @Transactional 注解使用
     *
     * @param entity 实体
     * @param props  关联属性
     * @return 保存结果
     */
    public SimpleSaveResult<T> updateAndCheckAssociations(T entity, TypedProp.Association<?, ?>... props) {
        return doSaveAndCheckAssociations(SaveMode.UPDATE_ONLY, entity, props);
    }
    
    /**
     * 更新数据，并且检查关联数据是否存在，如果不存在则抛出异常
     * <br>
     * 在 service 层调用时建议搭配 @Transactional 注解使用
     *
     * @param input 实体
     * @param props 关联属性
     * @return 保存结果
     */
    public SimpleSaveResult<T> updateAndCheckAssociations(Input<T> input, TypedProp.Association<?, ?>... props) {
        return updateAndCheckAssociations(input.toEntity(), props);
    }
    
    /**
     * 更新数据，并且检查所有关联数据是否存在，如果不存在则抛出异常
     * <br>
     * 在 service 层调用时建议搭配 <code>@Transactional</code> 注解使用
     *
     * @param entity 实体
     * @return 保存结果
     */
    public SimpleSaveResult<T> updateAndCheckAssociations(T entity) {
        return doSaveAndCheckAssociations(SaveMode.UPDATE_ONLY, entity);
    }
    
    /**
     * 更新数据，并且检查所有关联数据是否存在，如果不存在则抛出异常
     * <br>
     * 在 service 层调用时建议搭配 <code>@Transactional</code> 注解使用
     *
     * @param input 实体
     * @return 保存结果
     */
    public SimpleSaveResult<T> updateAndCheckAssociations(Input<T> input) {
        return updateAndCheckAssociations(input.toEntity());
    }
    
    
    /**
     * 根据条件更新属性值
     *
     * @param condition  条件
     * @param prop       属性表达式
     * @param expression 属性表达式
     * @param <V>        属性值类型
     */
    public <V> void updatePropertyByCondition(Predicate condition, PropExpression<V> prop, Expression<V> expression) {
        sql
                .createUpdate(table)
                .set(prop, expression)
                .where(condition)
                .execute();
    }
    
    /**
     * 根据条件更新属性值
     *
     * @param condition 条件
     * @param prop      属性表达式
     * @param value     属性值
     * @param <V>       属性值类型
     */
    public <V> void updatePropertyByCondition(Predicate condition, PropExpression<V> prop, V value) {
        sql
                .createUpdate(table)
                .set(prop, value)
                .where(condition)
                .execute();
    }
    
    /**
     * 根据 ID 更新属性值
     *
     * @param id    ID
     * @param prop  属性表达式
     * @param value 属性值
     * @param <V>   属性值类型
     */
    public <V> void updatePropertyById(Object id, PropExpression<V> prop, V value) {
        updatePropertyByCondition(
                table.getId().eq(id),
                prop,
                value
        );
    }
    
    /**
     * 根据 ID 更新属性值
     *
     * @param id         ID
     * @param prop       属性表达式
     * @param expression 属性表达式
     * @param <V>        属性值类型
     */
    public <V> void updatePropertyById(Object id, PropExpression<V> prop, Expression<V> expression) {
        updatePropertyByCondition(
                table.getId().eq(id),
                prop,
                expression
        );
    }
    
    /**
     * 根据 ID 删除数据
     *
     * @param id ID
     * @return 删除结果
     */
    public DeleteResult deleteById(Object id) {
        return sql.deleteById(entityType, id);
    }
    
    /**
     * 根据 ID 列表删除数据
     *
     * @param ids ID 列表
     * @return 删除结果
     */
    public DeleteResult deleteByIds(Iterable<?> ids) {
        return sql.deleteByIds(entityType, ids);
    }
    
    /**
     * 根据属性值判断是否存在
     *
     * @param prop  属性表达式
     * @param value 属性值
     * @return 是否存在
     */
    public <V> boolean existsBy(PropExpression<V> prop, V value) {
        return sql.createQuery(table)
                .where(prop.eq(value))
                .exists();
    }
    
    
}
