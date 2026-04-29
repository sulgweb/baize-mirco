-- 已有旧表 users 且无 role 列时执行
ALTER TABLE users
    ADD COLUMN role TINYINT NOT NULL DEFAULT 2 COMMENT '0超管 1管理员 2用户' AFTER age;
