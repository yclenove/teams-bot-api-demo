# Changelog

## 2026-06-15（文档端口修复）
- Summary: 默认端口改为 8088，文档打包进 classpath 静态资源，修复 /docs 404
- Affected: application.properties, WebConfig, static/docs/, README, docs/*.html
- Impact: 避免与 Zookeeper Jetty(8080) 冲突；启动后访问 http://localhost:8088/docs/glossary.html

## 2026-06-15（更新）
- Summary: README 扩写、新增术语解释页、项目降级为 JDK 8（Spring Boot 2.7.18）
- Affected:
  - `pom.xml` — Java 1.8、Spring Boot 2.7.18
  - `src/main/java/**` — jakarta → javax.validation
  - `docs/glossary.html` — 新增术语解释（Activity、信封、Attachment 等）
  - `docs/*.html` — 导航增加术语页、补充零基础说明
  - `README.md` — 详细说明上下游分工、环境、接口、FAQ
  - `bot/model/*` — 补充 JavaDoc 解释「信封」含义
- Impact: 降低 JDK 要求至 8；文档不再预设读者已了解 Bot Framework

## 2026-06-15
- Summary: 初始化 teams-bot-api-demo 项目：Adaptive Card 实体类、REST API 示例、HTML 文档包
- Affected:
  - Card 实体类、REST 接口、HTML 文档包、README
- Impact: 提供 Teams Bot 下游 API 完整可运行示例，上游 Bot 可直接对接
