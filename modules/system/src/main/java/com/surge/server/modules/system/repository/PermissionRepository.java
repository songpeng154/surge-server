package com.surge.server.modules.system.repository;

import com.surge.server.infra.orm.repository.BaseRepository;
import com.surge.server.modules.system.entity.Permission;
import com.surge.server.modules.system.entity.PermissionTable;
import com.surge.server.modules.system.entity.Tables;
import org.babyfish.jimmer.sql.JSqlClient;
import org.springframework.stereotype.Repository;

@Repository
public class PermissionRepository extends BaseRepository<Permission> {
    private final PermissionTable table = Tables.PERMISSION_TABLE;
    
    public PermissionRepository(JSqlClient sql) {
        super(sql, Permission.class, Tables.PERMISSION_TABLE);
    }
}
