# Changelog

## 2026-06-15
- Summary: 初始化 teams-bot-api-demo 项目：Adaptive Card 实体类、REST API 示例、HTML 文档包
- Affected:
  - `pom.xml` — Spring Boot 3.2 + bot-schema
  - `src/main/java/com/example/teamsbot/card/model/*` — 10 个 Card 实体类
  - `src/main/java/com/example/teamsbot/bot/model/*` — Bot Activity 信封
  - `src/main/java/com/example/teamsbot/card/builder/CardBuilders.java` — 3 种预置 Card
  - `src/main/java/com/example/teamsbot/api/*` — 7 个 REST 接口
  - `docs/*.html` — 5 页 HTML 文档包
  - `README.md`
- Impact: 提供 Teams Bot 下游 API 完整可运行示例与自包含文档，上游 Bot 可直接对接
