# teams-bot-api-demo

Teams Bot **下游 Java API** 完整示例：Adaptive Card 实体类、REST 接口、HTML 文档包。

> 上游 Teams Bot 调用本服务获取 Card JSON 或处理 Submit 数据，本服务**不需要**接入 Bot Framework 消息收发。

## 功能

- Adaptive Card 常用实体类（TextBlock、Input.ChoiceSet、Action.Submit 等）
- 3 种预置 Card Builder（WorkTracker 表单、审批、任务状态）
- 7 个 REST API 示例（GET Card / GET Activity / POST Submit）
- 自包含 HTML 文档包（集成指南 + 实体类参考 + curl 示例）

## 快速开始

```bash
git clone https://github.com/yclenove/teams-bot-api-demo.git
cd teams-bot-api-demo
mvn spring-boot:run
```

- API：`http://localhost:8080/api/teams/cards/work-tracker`
- 文档：`http://localhost:8080/docs/index.html`

## 文档包

| 页面 | 内容 |
|------|------|
| [docs/index.html](docs/index.html) | 首页、架构概览 |
| [docs/adaptive-cards.html](docs/adaptive-cards.html) | Adaptive Card 结构与 jar 包现状 |
| [docs/teams-bot-integration.html](docs/teams-bot-integration.html) | 上游 Bot 集成流程 |
| [docs/entity-classes.html](docs/entity-classes.html) | Java 实体类参考 |
| [docs/api-examples.html](docs/api-examples.html) | curl 接口示例 |

## 项目结构

```
src/main/java/com/example/teamsbot/
├── card/model/          # Adaptive Card 实体类
├── card/builder/        # CardBuilders 预置构建器
├── bot/model/           # Bot Activity 信封
├── api/                 # REST Controller
└── api/dto/             # 请求/响应 DTO
docs/                    # HTML 文档包
```

## 依赖

| 依赖 | 用途 |
|------|------|
| Spring Boot Web | REST API |
| Jackson | JSON 序列化 |
| bot-schema (可选) | Bot Activity 参考 |

> **注意**：Microsoft 未提供后端 Java 版 Adaptive Card 实体类 jar，本项目使用自建 POJO + Jackson。

## 参考链接

- [Adaptive Cards](https://adaptivecards.io/)
- [Bot Framework 发送 Adaptive Card](https://learn.microsoft.com/azure/bot-service/bot-builder-howto-add-media-attachments)
- [Teams Bot 对话基础](https://learn.microsoft.com/microsoftteams/platform/bots/how-to/conversations/conversation-basics)

## License

MIT
