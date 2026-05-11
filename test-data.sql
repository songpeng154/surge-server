SET FOREIGN_KEY_CHECKS = 0;                                                                                                 surge-modules/surge-module-system +16
                                                                                                                                 surge-modules/surge-module-sys +23 -1
     TRUNCATE TABLE sys_role_permission;                                                                                         test-data.sql                     +93
     TRUNCATE TABLE sys_user_role;
TRUNCATE TABLE sys_permission;
TRUNCATE TABLE sys_user;
TRUNCATE TABLE sys_role;
TRUNCATE TABLE sys_organization;

SET FOREIGN_KEY_CHECKS = 1;
-- ==================== 组织机构 ====================

INSERT INTO sys_organization (id, name, parent_id, type, status, deleted) VALUES
(1, '总公司', NULL, 'COMPANY', 'ENABLED', 0),
(2, '技术部', 1, 'DEPARTMENT', 'ENABLED', 0),
(3, '产品部', 1, 'DEPARTMENT', 'ENABLED', 0),
(4, '前端组', 2, 'TEAM', 'ENABLED', 0),
(5, '后端组', 2, 'TEAM', 'ENABLED', 0),
(6, '测试组', 2, 'TEAM', 'DISABLED', 0);

-- ==================== 角色 ====================
INSERT INTO sys_role (id, name, code, status, description, deleted) VALUES
(1, '超级管理员', 'super_admin', 'ENABLED', '拥有所有权限', 0),
(2, '普通管理员', 'admin', 'ENABLED', '普通管理员', 0),
(3, '普通用户', 'user', 'ENABLED', '普通用户', 0),
(4, '访客', 'guest', 'DISABLED', '已禁用的访客角色', 0);

-- ==================== 用户 ====================
INSERT INTO sys_user (id, organization_id, account, password, email, phone_number, status, nickname, avatar, gender, deleted) VALUES
(1, 1, 'admin',    '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'admin@surge.com',    '13800000001', 'ENABLED',  '超级管理员', '', 'MALE',    0),
(2, 5, 'zhangsan', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'zhangsan@surge.com', '13800000002', 'ENABLED',  '张三',       '', 'MALE',    0),
(3, 4, 'lisi',     '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'lisi@surge.com',     '13800000003', 'ENABLED',  '李四',       '', 'FEMALE',  0),
(4, 3, 'wangwu',   '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'wangwu@surge.com',   '13800000004', 'DISABLED', '王五',       '', 'MALE',    0),
(5, 5, 'zhaoliu',  '$2a$10$N9qo8uLOickgx2ZMRZoMye', 'zhaoliu@surge.com',  '13800000005', 'ENABLED',  '赵六',       '', 'UNKNOWN', 0);

-- ==================== 用户-角色关联 ====================
INSERT INTO sys_user_role (id, user_id, role_id, deleted) VALUES
(1, 1, 1, 0),  -- admin     -> 超级管理员
(2, 2, 2, 0),  -- zhangsan  -> 普通管理员
(3, 2, 3, 0),  -- zhangsan  -> 普通用户（多角色）
(4, 3, 3, 0),  -- lisi      -> 普通用户
(5, 5, 3, 0);  -- zhaoliu   -> 普通用户

-- ==================== 权限（目录 → 菜单 → 按钮）====================

-- 一级目录
INSERT INTO sys_permission (id, name, parent_id, type, path, permission, icon, sort_num, deleted) VALUES
(100, '系统管理', NULL, 'DIRECTORY', '/system', NULL, 'settings', 1, 0);

-- 二级菜单
INSERT INTO sys_permission (id, name, parent_id, type, path, permission, icon, sort_num, deleted) VALUES
(200, '用户管理', 100, 'MENU', '/system/user', NULL, 'user', 1, 0),
(201, '角色管理', 100, 'MENU', '/system/role', NULL, 'role', 2, 0),
(202, '菜单管理', 100, 'MENU', '/system/menu', NULL, 'menu', 3, 0),
(203, '组织管理', 100, 'MENU', '/system/org',  NULL, 'org',  4, 0);

-- 用户管理 - 按钮权限
INSERT INTO sys_permission (id, name, parent_id, type, path, permission, icon, sort_num, deleted) VALUES
(300, '用户新增', 200, 'BUTTON', NULL, 'system:user:create',       NULL, 1, 0),
(301, '用户编辑', 200, 'BUTTON', NULL, 'system:user:update',       NULL, 2, 0),
(302, '用户删除', 200, 'BUTTON', NULL, 'system:user:delete',       NULL, 3, 0),
(303, '用户查询', 200, 'BUTTON', NULL, 'system:user:query',        NULL, 4, 0),
(304, '分配角色', 200, 'BUTTON', NULL, 'system:user:assign-roles', NULL, 5, 0);

-- 角色管理 - 按钮权限
INSERT INTO sys_permission (id, name, parent_id, type, path, permission, icon, sort_num, deleted) VALUES
(310, '角色新增', 201, 'BUTTON', NULL, 'system:role:create',  NULL, 1, 0),
(311, '角色编辑', 201, 'BUTTON', NULL, 'system:role:update',  NULL, 2, 0),
(312, '角色删除', 201, 'BUTTON', NULL, 'system:role:delete',  NULL, 3, 0),
(313, '角色查询', 201, 'BUTTON', NULL, 'system:role:query',   NULL, 4, 0),
(314, '分配权限', 201, 'BUTTON', NULL, 'system:role:assign',  NULL, 5, 0);

-- 菜单管理 - 按钮权限
INSERT INTO sys_permission (id, name, parent_id, type, path, permission, icon, sort_num, deleted) VALUES
(320, '菜单新增', 202, 'BUTTON', NULL, 'system:menu:create',  NULL, 1, 0),
(321, '菜单编辑', 202, 'BUTTON', NULL, 'system:menu:update',  NULL, 2, 0),
(322, '菜单删除', 202, 'BUTTON', NULL, 'system:menu:delete',  NULL, 3, 0);

-- 组织管理 - 按钮权限
INSERT INTO sys_permission (id, name, parent_id, type, path, permission, icon, sort_num, deleted) VALUES
(330, '组织新增', 203, 'BUTTON', NULL, 'system:org:create',   NULL, 1, 0),
(331, '组织编辑', 203, 'BUTTON', NULL, 'system:org:update',   NULL, 2, 0),
(332, '组织删除', 203, 'BUTTON', NULL, 'system:org:delete',   NULL, 3, 0);

-- ==================== 角色-权限关联 ====================

-- 超级管理员：全部权限
INSERT INTO sys_role_permission (id, role_id, permission_id, deleted) VALUES
(1,  1, 100, 0), (2,  1, 200, 0), (3,  1, 201, 0), (4,  1, 202, 0), (5,  1, 203, 0),
(6,  1, 300, 0), (7,  1, 301, 0), (8,  1, 302, 0), (9,  1, 303, 0), (10, 1, 304, 0),
(11, 1, 310, 0), (12, 1, 311, 0), (13, 1, 312, 0), (14, 1, 313, 0), (15, 1, 314, 0),
(16, 1, 320, 0), (17, 1, 321, 0), (18, 1, 322, 0),
(19, 1, 330, 0), (20, 1, 331, 0), (21, 1, 332, 0);

-- 普通管理员：用户管理全部 + 角色查询
INSERT INTO sys_role_permission (id, role_id, permission_id, deleted) VALUES
(22, 2, 200, 0), (23, 2, 201, 0),
(24, 2, 300, 0), (25, 2, 301, 0), (26, 2, 302, 0), (27, 2, 303, 0), (28, 2, 304, 0),
(29, 2, 313, 0);

-- 普通用户：只有查询权限
INSERT INTO sys_role_permission (id, role_id, permission_id, deleted) VALUES
(30, 3, 200, 0), (31, 3, 201, 0),
(32, 3, 303, 0), (33, 3, 313, 0);
