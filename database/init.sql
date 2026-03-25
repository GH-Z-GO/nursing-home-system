-- CET-4 背单词系统 - 完整数据库初始化脚本
-- 执行顺序：1. 建表 2. 插入基础数据 3. 插入词汇数据

-- 创建数据库
CREATE DATABASE IF NOT EXISTS cet4_db 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;
-- COLLATE utf8mb4 ;

USE cet4_db;

-- 1. 用户表
CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `username` VARCHAR(50) NOT NULL UNIQUE,
    `nickname` VARCHAR(50) DEFAULT '学习者',
    `avatar` VARCHAR(255) DEFAULT NULL,
    `email` VARCHAR(100) DEFAULT NULL,
    `password` VARCHAR(255) DEFAULT NULL,
    `daily_goal` INT DEFAULT 20,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 2. 单词表
CREATE TABLE IF NOT EXISTS `word` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `word` VARCHAR(100) NOT NULL,
    `phonetic_uk` VARCHAR(100) DEFAULT NULL,
    `phonetic_us` VARCHAR(100) DEFAULT NULL,
    `translation` TEXT,
    `definition` TEXT,
    `difficulty` TINYINT DEFAULT 1,
    `category` VARCHAR(50) DEFAULT 'cet4',
    `frequency` INT DEFAULT 0,
    `tags` VARCHAR(255) DEFAULT NULL,
    `is_core` TINYINT DEFAULT 0,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY `uk_word` (`word`),
    INDEX `idx_category` (`category`),
    INDEX `idx_frequency` (`frequency` DESC),
    INDEX `idx_is_core` (`is_core`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 3. 真题例句表
CREATE TABLE IF NOT EXISTS `word_example` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `word_id` BIGINT NOT NULL,
    `example_en` TEXT NOT NULL,
    `example_cn` TEXT,
    `source` VARCHAR(100) DEFAULT NULL,
    `year` INT DEFAULT NULL,
    `month` INT DEFAULT NULL,
    `question_type` VARCHAR(50) DEFAULT NULL,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`word_id`) REFERENCES `word`(`id`) ON DELETE CASCADE,
    INDEX `idx_word_id` (`word_id`),
    INDEX `idx_year` (`year`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 4. 学习记录表
CREATE TABLE IF NOT EXISTS `study_record` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `user_id` BIGINT NOT NULL,
    `word_id` BIGINT NOT NULL,
    `status` TINYINT DEFAULT 0,
    `study_count` INT DEFAULT 0,
    `correct_count` INT DEFAULT 0,
    `error_count` INT DEFAULT 0,
    `proficiency` INT DEFAULT 0,
    `next_review_time` TIMESTAMP NULL,
    `last_study_time` TIMESTAMP NULL,
    `stage` TINYINT DEFAULT 0,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`word_id`) REFERENCES `word`(`id`) ON DELETE CASCADE,
    UNIQUE KEY `uk_user_word` (`user_id`, `word_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 5. 生词本表
CREATE TABLE IF NOT EXISTS `notebook` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `user_id` BIGINT NOT NULL,
    `word_id` BIGINT NOT NULL,
    `note` TEXT,
    `tags` VARCHAR(255) DEFAULT NULL,
    `is_mastered` TINYINT DEFAULT 0,
    `add_time` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`word_id`) REFERENCES `word`(`id`) ON DELETE CASCADE,
    UNIQUE KEY `uk_user_word_notebook` (`user_id`, `word_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 6. 每日打卡表
CREATE TABLE IF NOT EXISTS `daily_checkin` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `user_id` BIGINT NOT NULL,
    `checkin_date` DATE NOT NULL,
    `study_count` INT DEFAULT 0,
    `review_count` INT DEFAULT 0,
    `study_duration` INT DEFAULT 0,
    `is_completed` TINYINT DEFAULT 0,
    `consecutive_days` INT DEFAULT 0,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    UNIQUE KEY `uk_user_date` (`user_id`, `checkin_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 7. 导入记录表
CREATE TABLE IF NOT EXISTS `import_record` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `user_id` BIGINT NOT NULL,
    `file_name` VARCHAR(255) NOT NULL,
    `file_type` VARCHAR(20) NOT NULL,
    `file_path` VARCHAR(500) DEFAULT NULL,
    `word_count` INT DEFAULT 0,
    `success_count` INT DEFAULT 0,
    `fail_count` INT DEFAULT 0,
    `status` TINYINT DEFAULT 0,
    `error_msg` TEXT,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 8. 自定义词库表
CREATE TABLE IF NOT EXISTS `custom_word` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `import_id` BIGINT NOT NULL,
    `user_id` BIGINT NOT NULL,
    `word` VARCHAR(100) NOT NULL,
    `phonetic` VARCHAR(100) DEFAULT NULL,
    `translation` TEXT,
    `example` TEXT,
    `is_synced` TINYINT DEFAULT 0,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`import_id`) REFERENCES `import_record`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 9. 听写记录表
CREATE TABLE IF NOT EXISTS `dictation_record` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `user_id` BIGINT NOT NULL,
    `word_id` BIGINT NOT NULL,
    `user_input` VARCHAR(255),
    `is_correct` TINYINT DEFAULT 0,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`word_id`) REFERENCES `word`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入默认用户
INSERT INTO `user` (`username`, `nickname`, `daily_goal`) VALUES
('default', '学习者', 20);

-- 插入核心词汇（20个示例）
INSERT INTO `word` (`word`, `phonetic_uk`, `phonetic_us`, `translation`, `definition`, `category`, `frequency`, `is_core`, `tags`) VALUES
('abandon', '/əˈbændən/', '/əˈbændən/', 'v. 放弃，抛弃', 'to leave somebody with no intention of returning', 'cet4', 45, 1, '高频,阅读'),
('ability', '/əˈbɪləti/', '/əˈbɪləti/', 'n. 能力，才能', 'the fact that somebody is able to do something', 'cet4', 38, 1, '高频,写作'),
('abroad', '/əˈbrɔːd/', '/əˈbrɔːd/', 'adv. 在国外', 'in or to a foreign country', 'cet4', 32, 1, '高频,听力'),
('absolute', '/ˈæbsəluːt/', '/ˈæbsəluːt/', 'adj. 绝对的', 'total and complete', 'cet4', 25, 1, '高频,阅读'),
('absorb', '/əbˈsɔːb/', '/əbˈsɔːrb/', 'v. 吸收', 'to take in a liquid, gas or other substance', 'cet4', 30, 1, '高频,阅读'),
('abstract', '/ˈæbstrækt/', '/ˈæbstrækt/', 'adj. 抽象的', 'based on general ideas', 'cet4', 22, 1, '高频,阅读'),
('abundant', '/əˈbʌndənt/', '/əˈbʌndənt/', 'adj. 丰富的', 'existing in large quantities', 'cet4', 18, 1, '高频,阅读'),
('academic', '/ˌækəˈdemɪk/', '/ˌækəˈdemɪk/', 'adj. 学术的', 'connected with education', 'cet4', 42, 1, '高频,写作'),
('academy', '/əˈkædəmi/', '/əˈkædəmi/', 'n. 学院', 'a school or college for special training', 'cet4', 15, 1, '高频,阅读'),
('accelerate', '/əkˈseləreɪt/', '/əkˈseləreɪt/', 'v. 加速', 'to make something happen faster', 'cet4', 20, 1, '高频,阅读'),
('accept', '/əkˈsept/', '/əkˈsept/', 'v. 接受', 'to take willingly something that is offered', 'cet4', 55, 1, '高频,写作'),
('access', '/ˈækses/', '/ˈækses/', 'n. 通道', 'a way of entering or reaching a place', 'cet4', 48, 1, '高频,阅读'),
('accident', '/ˈæksɪdənt/', '/ˈæksɪdənt/', 'n. 事故', 'an unpleasant event that happens unexpectedly', 'cet4', 35, 1, '高频,听力'),
('accompany', '/əˈkʌmpəni/', '/əˈkʌmpəni/', 'v. 陪伴', 'to travel or go somewhere with somebody', 'cet4', 25, 1, '高频,阅读'),
('accomplish', '/əˈkʌmplɪʃ/', '/əˈkʌmplɪʃ/', 'v. 完成', 'to succeed in doing or completing something', 'cet4', 28, 1, '高频,写作'),
('accordingly', '/əˈkɔːdɪŋli/', '/əˈkɔːrdɪŋli/', 'adv. 因此', 'in a way that is appropriate', 'cet4', 18, 1, '高频,写作'),
('account', '/əˈkaʊnt/', '/əˈkaʊnt/', 'n. 账户', 'an arrangement with a bank', 'cet4', 52, 1, '高频,阅读'),
('accumulate', '/əˈkjuːmjəleɪt/', '/əˈkjuːmjəleɪt/', 'v. 积累', 'to gradually get more and more of something', 'cet4', 22, 1, '高频,阅读'),
('accurate', '/ˈækjərət/', '/ˈækjərət/', 'adj. 准确的', 'correct and true in every detail', 'cet4', 28, 1, '高频,写作'),
('accuse', '/əˈkjuːz/', '/əˈkjuːz/', 'v. 指责', 'to say that somebody has done something wrong', 'cet4', 18, 1, '高频,阅读');






