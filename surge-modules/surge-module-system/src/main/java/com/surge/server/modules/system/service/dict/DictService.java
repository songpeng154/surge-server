package com.surge.server.modules.system.service.dict;

import com.surge.server.infra.orm.entity.PageParam;
import com.surge.server.infra.orm.entity.PageResult;
import com.surge.server.modules.system.model.entity.Dict;
import com.surge.server.modules.system.entity.dto.DictSaveDto;
import com.surge.server.modules.system.entity.dto.DictSummaryView;
import com.surge.server.modules.system.entity.dto.DictDetailView;
import org.babyfish.jimmer.Specification;

import java.util.List;

public interface DictService {
    
    /**
     * 根据条件获取全部字典
     *
     * @param specification 查询参数
     * @param sorts         排序字段
     * @return 字典列表
     */
    List<DictSummaryView> getListBySpec(Specification<Dict> specification, String sorts);
    
    /**
     * 根据条件获取字典分页列表
     *
     * @param pageParam     分页参数
     * @param specification 查询参数
     * @param sorts         排序字段
     * @return 字典列表
     */
    PageResult<DictSummaryView> getPageListBySpec(PageParam pageParam, Specification<Dict> specification, String sorts);
    
    /**
     * 根据 ID 获取字典详情
     *
     * @param id 字典 id
     * @return 字典详情
     */
    DictDetailView getDetailById(Long id);
    
    /**
     * 创建字典
     *
     * @param dictSaveDto 字典创建参数
     * @return 字典 id
     */
    long create(DictSaveDto dictSaveDto);
    
    /**
     * 更新字典
     *
     * @param id          字典 id
     * @param dictSaveDto 字典更新参数
     */
    void update(long id, DictSaveDto dictSaveDto);
    
    /**
     * 根据 ID 删除字典
     *
     * @param id 字典 id
     */
    void deleteById(Long id);
    
    /**
     * 确保字典存在
     *
     * @param id 字典 id
     */
    void ensureDictExist(Long id);
}

