# 小哈书 · Xiaohashu

一个仿小红书社区项目，主要包括笔记发布、点赞、收藏、关注等功能。平台需要满足高并发读写和数据一致性要求，确保用户操作的实时响应，并通过分布式架构实现高可用和高扩展性。

## 界面预览

**发现页** · 图文与视频笔记瀑布流

<img src="images/home.png" alt="小哈书发现页：分类导航和笔记瀑布流" width="1000">

**笔记详情** · 图片轮播、正文与评论互动

<img src="images/note-detail.png" alt="笔记详情：图片轮播、正文和评论互动区" width="1000">

**个人主页** · 用户资料、社交计数与已发布笔记

<img src="images/profile.png" alt="个人主页：用户信息、社交计数和已发布笔记" width="1000">

## 主要功能

- **账号与资料**：手机号验证码 / 密码登录、注册、退出登录、资料修改与密码更新。
- **笔记与互动**：图文 / 视频笔记发布、编辑、查询、删除、置顶、可见性设置，以及点赞、收藏。
- **用户关系**：关注、取关、关注列表与粉丝列表分页查询。
- **评论**：一级评论、二级回复、图片评论、点赞与删除。
- **搜索与统计**：笔记 / 用户搜索、关键词高亮、排序筛选，以及互动计数和定时数据对齐。

## 技术与架构

| 类别 | 主要技术 |
| --- | --- |
| 开发框架 | Java 17、Spring Boot、Spring Cloud Alibaba、Maven |
| 服务治理 | Nacos、Gateway、OpenFeign、Sa-Token |
| 数据存储 | MySQL、MyBatis、Cassandra |
| 缓存设计 | Redis、Caffeine、Redis Bloom、Lua |
| 异步处理 | RocketMQ、BufferTrigger、RateLimiter、Spring Retry |
| 搜索引擎 | Elasticsearch、Canal |
| 分布式 ID 与调度 | Leaf、ZooKeeper、XXL-JOB |
| 对象存储 | MinIO、阿里云 OSS、七牛云 OSS |
| 部署运维 | Nginx、Docker Compose、Logback |

### 微服务架构

<img src="images/architecture.png" alt="小哈书系统全景：用户、Web 前端、网关、微服务、基础设施、数据存储与工程部署" width="1200">

### 关键技术设计

- **网关与服务治理**：以 Gateway 作为统一入口，集中处理路由转发、负载均衡和 Sa-Token 鉴权，向下游透传用户身份；结合 Nacos 管理服务注册与配置，通过 OpenFeign 完成服务间调用。
- **高并发读**：针对用户信息、笔记详情等高频查询，使用 Caffeine 本地缓存与 Redis 构建二级缓存，减少远程访问和数据库查询；结合空值缓存、随机过期时间应对缓存穿透与集中失效，使用 `CompletableFuture` 并发获取笔记详情所需的用户信息与正文，缩短串行调用链路。
- **高并发写**：点赞、收藏、关注等互动先通过 Redis 与 Lua 完成状态判断和原子更新，再通过 RocketMQ 异步落库，并以顺序消息维护相关操作的处理顺序；消费端结合 RateLimiter 限流、BufferTrigger 聚合与批量写入，缓解突发流量对数据库的冲击。
- **数据一致性**：笔记更新、删除时清理 Redis 缓存，并通过 MQ 广播通知各实例删除本地缓存，降低多级缓存中的旧数据残留风险；针对异步计数记录日增量，由 XXL-JOB 分片任务以业务明细为基准校准 MySQL 与 Redis 计数，并触发搜索文档重建，通过定时补偿实现最终一致性。
- **存储解耦**：MySQL 保存用户、关系和笔记元数据，笔记与评论正文交由独立 KV 服务存入 Cassandra，通过内容标识关联，分离结构化数据与正文的存储职责；图片、视频交由对象存储服务管理，以工厂与策略模式适配 MinIO、阿里云和七牛云，支持通过配置切换存储实现。
- **搜索与索引同步**：使用 Elasticsearch 承担笔记、用户的关键词检索，支持高亮、条件筛选和自定义评分；搜索服务消费 Canal 订阅的 MySQL 变更，回查业务数据并更新索引，使搜索文档随业务数据变化而同步。
- **分布式 ID**：将 Leaf 封装为独立服务，统一提供号段与雪花算法 ID，供用户、笔记、评论等服务按需调用，减少业务模块与 ID 生成逻辑的耦合。
- **公共组件复用**：将用户上下文、接口日志和 JSON 配置封装为自定义 Starter，统一异常处理、参数校验与响应模型，减少各微服务重复实现基础能力。

## 项目结构

```text
xiaohashu/
├── pom.xml                                # Maven 父工程与依赖管理
├── xiaoha-framework/                      # 通用工具与业务 Starter
│   ├── xiaoha-common/                     # 响应、异常、校验与工具类
│   ├── xiaoha-spring-boot-starter-biz-context/
│   ├── xiaoha-spring-boot-starter-biz-operationlog/
│   └── xiaoha-spring-boot-starter-jackson/
├── xiaohashu-gateway/                      # 网关路由与统一鉴权
├── xiaohashu-auth/                         # 登录、注册与短信验证
├── xiaohashu-user/                         # 用户资料与账号管理
├── xiaohashu-user-relation/                # 关注、取关与粉丝关系
├── xiaohashu-note/                         # 笔记与点赞、收藏
├── xiaohashu-comment/                      # 评论、回复与评论互动
├── xiaohashu-count/                        # 计数查询与异步聚合
├── xiaohashu-data-align/                   # 定时计数对齐与补偿
├── xiaohashu-search/                       # 内容检索与索引同步
├── xiaohashu-oss/                          # 文件存储策略
├── xiaohashu-kv/                           # 笔记与评论正文存储
├── xiaohashu-distributed-id-generator/     # Leaf 分布式 ID
├── images/                                # 图片相关
└── README.md
```

业务模块内部按 `*-api`（接口与 DTO）和 `*-biz`（业务实现）拆分。

## TODO

- [ ] 补齐个人主页的收藏、点赞与浏览记录列表。
- [ ] 增加关注用户的笔记动态，优化首页内容展示。
- [ ] 增加点赞、评论和关注的消息通知。
- [ ] 优化搜索体验，支持搜索历史与关键词建议。
- [ ] 完善消息重试与数据对齐，提升异步处理的可靠性。
- [ ] 补充部署说明、业务测试与性能压测。

## 本地配置

已有本地配置时请保留原文件。首次部署时，在各服务的 resources 或 resources/config 目录中复制对应环境的模板，去掉文件名中的 `.example`，按实际环境填写地址、库名、端口和凭据。默认启用 dev。请勿直接把真实值写入模板或公共配置。

- `bootstrap-dev.example.yml` → `bootstrap-dev.yml`，填写 Nacos 配置。生产环境使用 prod 对应文件。
- `application-dev.example.yml` → `application-dev.yml`，按服务配置中间件。生产环境使用 prod 对应文件。网关跨域来源应填写实际前端来源，XXL-JOB 令牌须与调度中心一致。
- 分布式 ID 服务将 `leaf.example.properties` 复制为 `leaf.properties`，配置 MySQL 和 ZooKeeper。该文件不随 Spring profile 自动切换。
- 仅在使用 MyBatis Generator 时复制 `generatorConfig.example.xml` 为 `generatorConfig.xml`，确认数据库、表和输出目录后再运行。

真实配置由 Git 忽略，仍可能随 resources 打入 JAR。请勿公开含真实配置的构建产物。
