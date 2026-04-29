-- 与 user 模块一致。密码存 BCrypt 哈希（60 字符左右）。默认超管由 user 服务 SuperAdminSeedRunner 创建
CREATE TABLE IF NOT EXISTS users (
    id CHAR(36) NOT NULL PRIMARY KEY,
    account VARCHAR(128) NOT NULL,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(128) NULL,
    age INT NULL,
    role TINYINT NOT NULL DEFAULT 2 COMMENT '0超管 1管理员 2用户',
    UNIQUE KEY uk_users_account (account)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
