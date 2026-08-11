package com.surge.server.modules.system.service.dict;

import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.orm.entity.PageParam;
import com.surge.server.infra.orm.entity.PageResult;
import com.surge.server.modules.system.enums.SystemCode;
import com.surge.server.modules.system.model.entity.Dict;
import com.surge.server.modules.system.entity.dto.DictSaveDto;
import com.surge.server.modules.system.entity.dto.DictSummaryView;
import com.surge.server.modules.system.entity.dto.DictDetailView;
import com.surge.server.modules.system.repository.DictRepository;
import lombok.RequiredArgsConstructor;
import org.babyfish.jimmer.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DictServiceImpl implements DictService {
    
    private final DictRepository dictRepository;
    
    /**
     * 获取全部字典
     *
     * @param specification 查询参数
     * @param sorts         排序字段
     * @return 字典列表
     */
    @Override
    public List<DictSummaryView> getListBySpec(Specification<Dict> specification, String sorts) {
        return dictRepository.findListBySpec(specification, sorts, DictSummaryView.class);
    }
    
    /**
     * 获取字典分页列表
     *
     * @param pageParam     分页参数
     * @param specification 查询参数
     * @param sorts         排序字段
     * @return 字典列表
     */
    @Override
    public PageResult<DictSummaryView> getPageListBySpec(
            PageParam pageParam,
            Specification<Dict> specification,
            String sorts
    ) {
        return dictRepository.findPageListBySpec(pageParam, specification, sorts, DictSummaryView.class);
    }
    
    /**
     * 获取字典详情
     *
     * @param id 字典 id
     * @return 字典详情
     */
    @Override
    public DictDetailView getDetailById(Long id) {
        DictDetailView dict = dictRepository.findById(id, DictDetailView.class);
        if (dict == null)
            throw new BusinessException(SystemCode.DICT_NOT_FOUND);
        return dict;
    }
    
    /**
     * 创建字典
     *
     * @param dictSaveDto 字典创建参数
     * @return 字典 id
     */
    @Override
    public long create(DictSaveDto dictSaveDto) {
        return dictRepository.insert(dictSaveDto).getModifiedEntity().id();
    }
    
    /**
     * 更新字典
     *
     * @param id          字典 id
     * @param dictSaveDto 字典更新参数
     */
    @Override
    public void update(long id, DictSaveDto dictSaveDto) {
        ensureDictExist(id);
        dictRepository.update(dictSaveDto.toEntityById(id));
    }
    
    /**
     * 删除字典
     *
     * @param id 字典 id
     */
    @Override
    public void deleteById(Long id) {
        ensureDictExist(id);
        dictRepository.deleteById(id);
    }
    
    /**
     * 确保字典存在
     *
     * @param id 字典 id
     */
    @Override
    public void ensureDictExist(Long id) {
        boolean b = dictRepository.validateDictExists(id);
        if (!b) throw new BusinessException(SystemCode.DICT_NOT_FOUND);
    }
}
