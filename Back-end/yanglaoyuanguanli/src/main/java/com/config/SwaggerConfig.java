
package com.config;

import org.springframework.context.annotation.ComponentScan;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.swagger2.annotations.EnableSwagger2;


@Configuration
//@EnableSwagger2 // 启用Swagger 2
//@ComponentScan(basePackages = {"com.controller"})
public class SwaggerConfig {
    @Bean
    public Docket api() {
        return new Docket(DocumentationType.SWAGGER_2)
                .select()
                // 扫描指定包下的控制器以生成文档
               .apis(RequestHandlerSelectors.basePackage("com.controller"))
                // 可以通过路径表达式来选择哪些路径的API会被记录
                .paths(PathSelectors.ant("/api/**"))
                .paths(PathSelectors.any())
                .build();
    }
    private ApiInfo apiInfo() {
        return new ApiInfoBuilder()
                .title("养老院管理系统")
                .description("养老院管理系统")
                .version("1.0.0")
                .build();
    }
}