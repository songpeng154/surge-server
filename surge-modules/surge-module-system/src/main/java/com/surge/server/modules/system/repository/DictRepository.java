package com.surge.server.modules.system.repository;

import com.surge.server.infra.orm.repository.BaseRepository;
import com.surge.server.modules.system.model.entity.Dict;
import com.surge.server.modules.system.model.entity.DictTable;
import com.surge.server.modules.system.model.entity.Tables;
import org.babyfish.jimmer.sql.JSqlClient;
import org.springframework.stereotype.Repository;

@Repository
public class DictRepository extends BaseRepository<Dict> {
    private final DictTable table = Tables.DICT_TABLE;
    
    public DictRepository(JSqlClient sql) {
        super(sql, Dict.class, Tables.DICT_TABLE);
    }
    
    /**
     * 验证字典是否存在
     *
     * @param id 字典 id
     * @return 存在 true 不存在 false
     */
    public boolean validateDictExists(long id) {
        return existsBy(table.id(), id);
    }
}
