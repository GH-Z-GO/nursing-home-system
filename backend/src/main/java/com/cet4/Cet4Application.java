package com.cet4;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CET-4 背单词系统 后端启动类
 */
@SpringBootApplication
@MapperScan("com.cet4.mapper")
public class Cet4Application {
    
    public static void main(String[] args) {
        SpringApplication.run(Cet4Application.class, args);
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     🎓 CET-4 背单词系统 后端服务启动成功！                    ║");
        System.out.println("║     📍 访问地址: http://localhost:8080/api                  ║");
        System.out.println("║     📚 Swagger文档: http://localhost:8080/api/swagger-ui   ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}
