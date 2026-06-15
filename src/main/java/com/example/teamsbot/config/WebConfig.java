package com.example.teamsbot.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

/**
 * 将项目根目录 docs/ 映射为 /docs/** 静态资源，便于本地浏览 HTML 文档包。
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String docsPath = Paths.get("docs").toAbsolutePath().toUri().toString();
        registry.addResourceHandler("/docs/**")
                .addResourceLocations(docsPath, "classpath:/static/docs/");
    }
}
