package com.example.teamsbot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Teams Bot 下游 API 演示应用入口。
 * 上游 Bot 调用本服务获取 Adaptive Card JSON 或 Bot Activity 信封。
 */
@SpringBootApplication
public class TeamsBotApiDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(TeamsBotApiDemoApplication.class, args);
    }
}
