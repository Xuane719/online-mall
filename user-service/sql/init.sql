/*!50601 SET character_set_client = utf8mb4 */;
/*!50601 SET character_set_connection = utf8mb4 */;
/*!50601 SET character_set_results = utf8mb4 */;

-- user_db
CREATE DATABASE IF NOT EXISTS user_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE user_db;

CREATE TABLE IF NOT EXISTS t_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0,
    INDEX idx_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 测试账号: test / 123456 (BCrypt加密)
INSERT IGNORE INTO t_user (username, password) VALUES ('test', '$2a$10$0EuihwEMuRawJdIRAa/TouVUlMyGp/APSJBW1wG3zV2qN8CV6DhUW');
