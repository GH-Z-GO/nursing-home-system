-- CET-4 背单词系统 数据库设计
-- 数据库: cet4_db
-- 字符集: utf8mb4

-- 1. 用户表
CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
    `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `password` VARCHAR(255) DEFAULT NULL COMMENT '密码（可选，本地版可空）',
    `daily_goal` INT DEFAULT 20 COMMENT '每日学习目标单词数',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX `idx_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 2. 单词主表（内置四级考纲词汇）
CREATE TABLE IF NOT EXISTS `word` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '单词ID',
    `word` VARCHAR(100) NOT NULL COMMENT '单词文本',
    `phonetic_uk` VARCHAR(100) DEFAULT NULL COMMENT '英式音标',
    `phonetic_us` VARCHAR(100) DEFAULT NULL COMMENT '美式音标',
    `translation` TEXT COMMENT '中文释义（JSON格式，支持多义词）',
    `definition` TEXT COMMENT '英文释义',
    `difficulty` TINYINT DEFAULT 1 COMMENT '难度等级 1-5',
    `category` VARCHAR(50) DEFAULT 'cet4' COMMENT '词库分类：cet4-考纲词汇, core-核心高频词, custom-自定义',
    `frequency` INT DEFAULT 0 COMMENT '考频（近3年真题出现次数）',
    `tags` VARCHAR(255) DEFAULT NULL COMMENT '标签，如：高频,阅读,听力',
    `is_core` TINYINT DEFAULT 0 COMMENT '是否核心词 0-否 1-是',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY `uk_word` (`word`),
    INDEX `idx_category` (`category`),
    INDEX `idx_frequency` (`frequency` DESC),
    INDEX `idx_is_core` (`is_core`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='单词表';

-- 3. 真题例句表（每个单词关联多个例句）
CREATE TABLE IF NOT EXISTS `word_example` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `word_id` BIGINT NOT NULL COMMENT '关联单词ID',
    `example_en` TEXT NOT NULL COMMENT '英文例句',
    `example_cn` TEXT COMMENT '中文翻译',
    `source` VARCHAR(100) DEFAULT NULL COMMENT '来源：如2024年6月四级真题阅读A',
    `year` INT DEFAULT NULL COMMENT '真题年份',
    `month` INT DEFAULT NULL COMMENT '真题月份 6/12',
    `question_type` VARCHAR(50) DEFAULT NULL COMMENT '题型：阅读/听力/翻译/写作',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`word_id`) REFERENCES `word`(`id`) ON DELETE CASCADE,
    INDEX `idx_word_id` (`word_id`),
    INDEX `idx_year` (`year`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='真题例句表';

-- 4. 学习记录表（艾宾浩斯记忆曲线）
CREATE TABLE IF NOT EXISTS `study_record` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `word_id` BIGINT NOT NULL COMMENT '单词ID',
    `status` TINYINT DEFAULT 0 COMMENT '状态：0-未学习, 1-学习中, 2-已掌握, 3-生疏',
    `study_count` INT DEFAULT 0 COMMENT '学习次数',
    `correct_count` INT DEFAULT 0 COMMENT '答对次数',
    `error_count` INT DEFAULT 0 COMMENT '答错次数',
    `proficiency` INT DEFAULT 0 COMMENT '熟练度 0-100',
    `next_review_time` TIMESTAMP NULL COMMENT '下次复习时间（艾宾浩斯）',
    `last_study_time` TIMESTAMP NULL COMMENT '最后学习时间',
    `stage` TINYINT DEFAULT 0 COMMENT '记忆阶段：0-新词,1-1天后,2-2天后,3-4天后,4-7天后,5-15天后,6-30天后',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`word_id`) REFERENCES `word`(`id`) ON DELETE CASCADE,
    UNIQUE KEY `uk_user_word` (`user_id`, `word_id`),
    INDEX `idx_next_review` (`user_id`, `next_review_time`),
    INDEX `idx_status` (`user_id`, `status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学习记录表';

-- 5. 生词本表
CREATE TABLE IF NOT EXISTS `notebook` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `word_id` BIGINT NOT NULL COMMENT '单词ID',
    `note` TEXT COMMENT '用户笔记',
    `tags` VARCHAR(255) DEFAULT NULL COMMENT '自定义标签',
    `is_mastered` TINYINT DEFAULT 0 COMMENT '是否已掌握 0-否 1-是',
    `add_time` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '添加时间',
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`word_id`) REFERENCES `word`(`id`) ON DELETE CASCADE,
    UNIQUE KEY `uk_user_word_notebook` (`user_id`, `word_id`),
    INDEX `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='生词本表';

-- 6. 每日打卡表
CREATE TABLE IF NOT EXISTS `daily_checkin` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `checkin_date` DATE NOT NULL COMMENT '打卡日期',
    `study_count` INT DEFAULT 0 COMMENT '当日学习单词数',
    `review_count` INT DEFAULT 0 COMMENT '当日复习单词数',
    `study_duration` INT DEFAULT 0 COMMENT '学习时长（分钟）',
    `is_completed` TINYINT DEFAULT 0 COMMENT '是否完成目标 0-否 1-是',
    `consecutive_days` INT DEFAULT 0 COMMENT '连续打卡天数',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    UNIQUE KEY `uk_user_date` (`user_id`, `checkin_date`),
    INDEX `idx_checkin_date` (`checkin_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='每日打卡表';

-- 7. 自定义词库导入记录表
CREATE TABLE IF NOT EXISTS `import_record` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `file_name` VARCHAR(255) NOT NULL COMMENT '文件名',
    `file_type` VARCHAR(20) NOT NULL COMMENT '文件类型：word/excel/pdf/image',
    `file_path` VARCHAR(500) DEFAULT NULL COMMENT '文件存储路径',
    `word_count` INT DEFAULT 0 COMMENT '导入单词数',
    `success_count` INT DEFAULT 0 COMMENT '成功导入数',
    `fail_count` INT DEFAULT 0 COMMENT '失败数',
    `status` TINYINT DEFAULT 0 COMMENT '状态：0-处理中, 1-成功, 2-失败',
    `error_msg` TEXT COMMENT '错误信息',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    INDEX `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='导入记录表';

-- 8. 自定义词库单词表（用户导入的单词）
CREATE TABLE IF NOT EXISTS `custom_word` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `import_id` BIGINT NOT NULL COMMENT '导入记录ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `word` VARCHAR(100) NOT NULL COMMENT '单词',
    `phonetic` VARCHAR(100) DEFAULT NULL COMMENT '音标',
    `translation` TEXT COMMENT '释义',
    `example` TEXT COMMENT '例句',
    `is_synced` TINYINT DEFAULT 0 COMMENT '是否已同步到主词库 0-否 1-是',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`import_id`) REFERENCES `import_record`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    INDEX `idx_import_id` (`import_id`),
    INDEX `idx_user_word` (`user_id`, `word`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='自定义词库单词表';

-- 9. 听写记录表
CREATE TABLE IF NOT EXISTS `dictation_record` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `word_id` BIGINT NOT NULL COMMENT '单词ID',
    `user_input` VARCHAR(255) COMMENT '用户输入',
    `is_correct` TINYINT DEFAULT 0 COMMENT '是否正确 0-否 1-是',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`word_id`) REFERENCES `word`(`id`) ON DELETE CASCADE,
    INDEX `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='听写记录表';

-- 10. 系统配置表
CREATE TABLE IF NOT EXISTS `system_config` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `config_key` VARCHAR(100) NOT NULL UNIQUE COMMENT '配置键',
    `config_value` TEXT COMMENT '配置值',
    `description` VARCHAR(255) DEFAULT NULL COMMENT '描述',
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统配置表';

-- 插入默认配置
INSERT INTO `system_config` (`config_key`, `config_value`, `description`) VALUES
('version', '1.0.0', '系统版本'),
('default_daily_goal', '20', '默认每日学习目标'),
('ebinhause_stages', '[1,2,4,7,15,30]', '艾宾浩斯复习间隔天数');

-- 插入默认用户（本地使用，无需登录）
INSERT INTO `user` (`username`, `nickname`, `daily_goal`) VALUES
('default', '学习者', 20);
