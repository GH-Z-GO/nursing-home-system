package com.cet4.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

@Configuration
public class DatabaseInitConfig {
    
    @Bean
    public CommandLineRunner initDatabase(DataSource dataSource) {
        return args -> {
            try (Connection conn = dataSource.getConnection();
                 Statement stmt = conn.createStatement()) {
                
                // 创建单词表
                stmt.execute("""
                    CREATE TABLE IF NOT EXISTS words (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        word VARCHAR(100) NOT NULL UNIQUE,
                        phonetic_uk VARCHAR(100),
                        phonetic_us VARCHAR(100),
                        definition TEXT,
                        translation TEXT,
                        example TEXT,
                        example_translation TEXT,
                        difficulty INTEGER DEFAULT 1,
                        review_count INTEGER DEFAULT 0,
                        correct_count INTEGER DEFAULT 0,
                        last_review_time BIGINT,
                        category VARCHAR(50)
                    )
                """);
                
                // 创建用户学习记录表
                stmt.execute("""
                    CREATE TABLE IF NOT EXISTS user_progress (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        word_id INTEGER NOT NULL,
                        status VARCHAR(20) DEFAULT 'new',
                        next_review_time BIGINT,
                        ease_factor REAL DEFAULT 2.5,
                        interval_days INTEGER DEFAULT 0,
                        FOREIGN KEY (word_id) REFERENCES words(id)
                    )
                """);
                
                // 创建词库分类表
                stmt.execute("""
                    CREATE TABLE IF NOT EXISTS categories (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        name VARCHAR(50) NOT NULL,
                        description TEXT,
                        word_count INTEGER DEFAULT 0
                    )
                """);
                
                System.out.println("数据库初始化完成！");
            }
        };
    }
}
