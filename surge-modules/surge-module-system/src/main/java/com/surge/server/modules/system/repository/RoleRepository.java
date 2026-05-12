package com.surge.server.modules.system.repository;

import com.surge.server.infra.orm.repository.BaseRepository;
import com.surge.server.modules.system.model.entity.Role;
import com.surge.server.modules.system.model.entity.RoleTable;
import com.surge.server.modules.system.model.entity.Tables;
import org.babyfish.jimmer.sql.JSqlClient;
import org.springframework.stereotype.Repository;

@Repository
public class RoleRepository extends BaseRepository<Role> {
    private final RoleTable table = Tables.ROLE_TABLE;
    
    public RoleRepository(JSqlClient sql) {
        super(sql, Role.class, Tables.ROLE_TABLE);
    }
    
    /**
     * 验证角色是否存在
     *
     * @param id 角色 id
     * @return 存在 true 不存在 false
     */
    public boolean validateRoleExists(long id) {
        return existsBy(table.id(), id);
    }
}
