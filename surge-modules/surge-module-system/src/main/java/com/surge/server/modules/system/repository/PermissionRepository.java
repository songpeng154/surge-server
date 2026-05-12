package com.surge.server.modules.system.repository;

import com.surge.server.infra.orm.repository.BaseRepository;
import com.surge.server.modules.system.model.entity.Permission;
import com.surge.server.modules.system.model.entity.PermissionTable;
import com.surge.server.modules.system.model.entity.Tables;
import org.babyfish.jimmer.View;
import org.babyfish.jimmer.sql.JSqlClient;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PermissionRepository extends BaseRepository<Permission> {
    private final PermissionTable table = Tables.PERMISSION_TABLE;
    
    public PermissionRepository(JSqlClient sql) {
        super(sql, Permission.class, Tables.PERMISSION_TABLE);
    }

    /**
     * 获取权限树
     *
     * @param viewType 视图类型
     * @return 权限树列表
     */
    public <V extends View<Permission>> List<V> findTree(Class<V> viewType) {
        return findTree(table.parentId(), viewType);
    }

    public boolean validatePermissionExists(long id) {
        return existsBy(table.id(), id);
    }
}
