# teams-bot-api-demo

Teams Bot **下游 Java API** 完整示例项目（**JDK 8**）：Adaptive Card 实体类、REST 接口、自包含 HTML 文档包。

仓库地址：[https://github.com/yclenove/teams-bot-api-demo](https://github.com/yclenove/teams-bot-api-demo)

---

## 这个项目是做什么的？

很多企业做 Teams 机器人时会分成两层：

| 层级 | 谁来做 | 做什么 |
|------|--------|--------|
| **上游** | Bot 团队 | 注册 Azure Bot、接入 Bot Framework SDK、与 Teams 收发消息 |
| **下游（你）** | 业务 Java 团队 | 提供 REST API：返回卡片 JSON、处理用户提交的表单数据 |

**本仓库模拟的是下游**：一个普通的 Spring Boot Web 服务。  
你**不需要**自己接 Bot、**不需要**配置 `/api/messages`、**不需要** Microsoft App ID。

上游 Bot 在用户说「新建任务」时，会 HTTP 调用你的接口；你把 Adaptive Card 的 JSON 返回给它；它再包装成 Bot 消息发给 Teams 用户。

> 不熟悉 Teams / Bot / Activity 等名词？请先阅读 [docs/glossary.html](docs/glossary.html)（术语解释），或启动服务后打开 `http://localhost:8088/docs/glossary.html`。

---

## 核心概念（30 秒版）

- **Adaptive Card**：一段 JSON，Teams 会渲染成表单（下拉框、输入框、提交按钮）。不是 HTML 页面。
- **Activity**：Bot Framework 里「一条消息」的 JSON 结构；可以只含文字，也可以含 Attachment（附件）。
- **Attachment**：Activity 里的附件；Adaptive Card 放在 Attachment 的 `content` 里，`contentType` 为 `application/vnd.microsoft.card.adaptive`。
- **Activity 信封类**：本项目对「外层 Activity JSON」的 Java 封装（`BotActivityResponse`、`BotAttachment`），方便直接返回完整 message 结构给上游 Bot。
- **Action.Submit**：卡片上的提交按钮；用户点击后，表单字段值会回传给上游 Bot，Bot 再 POST 到你的业务接口。

详细解释见文档包 **[术语解释](docs/glossary.html)**。

---

## 环境要求

| 项 | 要求 |
|----|------|
| JDK | **1.8（Java 8）** |
| Maven | 3.6+ |
| Spring Boot | 2.7.18（兼容 JDK 8 的最后一版 Spring Boot 2.x） |
| 默认端口 | **8088**（本机 8080 常被 Zookeeper 占用，勿与 Jetty 管理端口混淆） |

验证 JDK 版本：

```bash
java -version
# 应显示 1.8.x
```

---

## 快速开始

```bash
git clone https://github.com/yclenove/teams-bot-api-demo.git
cd teams-bot-api-demo
mvn spring-boot:run
```

启动成功后：

| 用途 | 地址 |
|------|------|
| 文档首页 | http://localhost:8088/docs/index.html |
| 术语解释 | http://localhost:8088/docs/glossary.html |
| WorkTracker 表单 Card API | http://localhost:8088/api/teams/cards/work-tracker |
| 健康检查（任意 GET 接口） | 见下方接口列表 |

获取一张表单 Card 示例：

```bash
curl -s "http://localhost:8088/api/teams/cards/work-tracker?legalEntity=公司1"
```

运行测试：

```bash
mvn test
```

---

## 两种对接方式（与上游 Bot 对齐）

### 方式 A：只返回 Adaptive Card JSON（**推荐，最常见**）

- 接口：`GET /api/teams/cards/*`
- 你返回：Card 本体（`type: AdaptiveCard`）
- 上游 Bot：自己创建 `Attachment`，设置 `contentType`，塞进 `Activity` 后发给 Teams

适用：上游已有统一的「Card → Activity」包装逻辑。

### 方式 B：返回完整 Bot Activity JSON

- 接口：`GET /api/teams/activities/*`
- 你返回：带 `attachments` 的 `message` 类型 Activity（即「Activity 信封」）
- 上游 Bot：可几乎原样转发给 Teams

适用：希望下游一次性给出「可直接发送」的完整消息 JSON。

---

## REST 接口一览

### 获取 Card（方式 A）

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/teams/cards/work-tracker?legalEntity=公司1` | WorkTracker 新建任务表单（与用户示例一致） |
| GET | `/api/teams/cards/approval?requestId=R001&...` | 审批卡片（Approve / Reject 按钮） |
| GET | `/api/teams/cards/task-status?taskId=T001&...` | 任务状态通知 + 打开详情链接 |

### 获取 Activity 信封（方式 B）

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/teams/activities/work-tracker?legalEntity=公司1` | message Activity + Adaptive Card Attachment |
| GET | `/api/teams/activities/text?text=Hello` | 纯文本 message Activity |

### 处理用户提交（上游 Bot 转发 Submit 数据）

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/teams/actions/work-tracker/submit` | 处理 WorkTracker 表单 Submit，返回确认 Card |
| POST | `/api/teams/actions/approval` | 处理审批同意/拒绝 |

Submit 请求体示例（由上游 Bot 从 `activity.value` 解析后转发）：

```json
{
  "taskType": "KYC",
  "legalEntity": "公司1",
  "operateType": "New",
  "formType": "operateSubmit",
  "userId": "29:xxx",
  "userName": "Alice"
}
```

更多 curl 示例见 [docs/api-examples.html](docs/api-examples.html)。

---

## 项目结构

```
teams-bot-api-demo/
├── docs/                          # HTML 文档包（浏览器直接打开）
│   ├── index.html                 # 文档首页
│   ├── glossary.html              # 术语解释（建议先读）
│   ├── adaptive-cards.html        # Adaptive Card 说明
│   ├── teams-bot-integration.html # 与上游 Bot 集成流程
│   ├── entity-classes.html        # Java 实体类参考
│   └── api-examples.html          # 接口 curl 示例
├── src/main/java/com/example/teamsbot/
│   ├── card/model/                # Adaptive Card 元素实体类（TextBlock、Input.* 等）
│   ├── card/builder/              # CardBuilders：预置 Card 工厂
│   ├── bot/model/                 # Bot Activity 信封类（BotActivityResponse 等）
│   ├── api/                       # REST Controller
│   └── api/dto/                   # 请求/响应 DTO
├── src/main/resources/cards/      # JSON 模板示例（可选方案）
└── pom.xml                        # JDK 8 + Spring Boot 2.7.18
```

---

## 实体类说明

Microsoft **没有**提供可用于 Spring Boot 后端的 Adaptive Card 全量实体 jar（Android SDK 不能用于服务端）。

本项目自建 POJO + Jackson 多态序列化，主要类：

| 类 | 对应 JSON |
|----|-----------|
| `AdaptiveCard` | Card 根对象 |
| `TextBlock` | 文本块 |
| `InputText` | 文本输入框 |
| `InputChoiceSet` | 下拉/单选 |
| `ActionSubmit` | 提交按钮 |
| `BotActivityResponse` | Bot message Activity（信封） |
| `BotAttachment` | Activity 内的 Attachment |

详见 [docs/entity-classes.html](docs/entity-classes.html)。

---

## Maven 依赖

```xml
<!-- Spring Boot Web（REST API） -->
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- 可选：Microsoft Bot Framework 协议类（Activity/Attachment 参考） -->
<dependency>
  <groupId>com.microsoft.bot</groupId>
  <artifactId>bot-schema</artifactId>
  <version>4.14.3</version>
</dependency>
```

Card 内容**不依赖** bot-schema；bot-schema 仅作 Activity 协议参考或后续扩展。

---

## 典型交互流程

```
1. 用户在 Teams 输入「new task」
2. 上游 Bot 调用 GET /api/teams/cards/work-tracker
3. 你的 API 返回 Adaptive Card JSON
4. 上游 Bot 包装为 Attachment → 发送 Activity → Teams 显示表单
5. 用户填写并点击 Submit
6. Teams 将表单值合并到 activity.value → 上游 Bot 收到
7. 上游 Bot 调用 POST /api/teams/actions/work-tracker/submit
8. 你的 API 处理业务，返回确认 Card JSON
9. 上游 Bot 再次发送 Card 给用户
```

流程图与 Azure 配置见 [docs/teams-bot-integration.html](docs/teams-bot-integration.html)。

---

## 文档包页面

| 页面 | 内容 |
|------|------|
| [docs/index.html](docs/index.html) | 首页、架构、快速开始 |
| [docs/glossary.html](docs/glossary.html) | **术语解释（Teams、Activity、信封、Attachment 等）** |
| [docs/adaptive-cards.html](docs/adaptive-cards.html) | Card JSON 结构、官方 jar 现状、三种实现方式 |
| [docs/teams-bot-integration.html](docs/teams-bot-integration.html) | 上游 Bot 集成、两种返回契约、安全建议 |
| [docs/entity-classes.html](docs/entity-classes.html) | Java 实体类清单与代码示例 |
| [docs/api-examples.html](docs/api-examples.html) | 全部接口 curl 与响应样例 |

---

## 常见问题

**Q：我需要引入 bot-builder 全套依赖吗？**  
A：不需要。下游只需 Spring Boot + Jackson + 本项目 Card POJO。

**Q：为什么叫「Activity 信封」？**  
A：Activity 是外层消息容器（像信封），Adaptive Card 是里面的内容（像信纸）。`BotActivityResponse` 帮你生成外层 JSON。

**Q：Card 在 Teams 不显示？**  
A：让上游检查 `contentType` 是否为 `application/vnd.microsoft.card.adaptive`，以及 Card JSON 是否合法。

**Q：Submit 后 Bot 没收到数据？**  
A：问题通常在上游 Bot 是否正确读取 `activity.value`，与下游 API 无关。

---

## 参考链接

- [Adaptive Cards 官网](https://adaptivecards.io/)
- [Bot Framework 发送 Adaptive Card 附件](https://learn.microsoft.com/azure/bot-service/bot-builder-howto-add-media-attachments)
- [Teams Bot 对话基础](https://learn.microsoft.com/microsoftteams/platform/bots/how-to/conversations/conversation-basics)

---

## License

MIT
