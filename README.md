# 🛒 Online Mall - 基于微服务架构的在线商城系统

> **课程**: 软件服务工程（YN3012180059）— 孙兴平老师<br>
> **技术栈**: Spring Boot 4.0 + Spring Cloud + Vue 3<br>
> **架构**: 微服务架构（用户/商品/订单/支付 + API网关）

---

## 📁 项目结构

```
online-mall/
├── common/                    # 公共模块（统一返回、异常处理）
├── user-service/              # 用户服务（端口 8081）
├── product-service/           # 商品服务（端口 8082）
├── order-service/             # 订单服务（端口 8083）- 核心跨服务
├── payment-service/           # 支付服务（端口 8084）
├── gateway-service/           # API 网关（端口 8080）
├── frontend/                  # Vue 3 前端
├── docker-compose.yml         # 容器编排
└── pom.xml                    # Maven 父 POM
```

## 🚀 快速开始

### 环境要求

- JDK 21+
- Maven 3.9+
- Docker & Docker Compose
- Node.js 18+ (前端)

### 一键部署（Docker Compose）

```bash
# 1. 启动所有基础设施（MySQL、Nacos、Sentinel、Seata）
docker-compose up -d mysql nacos sentinel seata-server

# 2. 等待基础设施就绪后，编译并启动微服务
mvn clean package -DskipTests
docker-compose up -d --build

# 3. 访问服务
# API 网关: http://localhost:8080
# Nacos 控制台: http://localhost:8848/nacos (nacos/nacos)
# Sentinel 控制台: http://localhost:8858 (sentinel/sentinel)
```

### 本地开发

```bash
# 1. 启动基础设施
docker-compose up -d mysql nacos sentinel seata-server

# 2. 依次启动各微服务
cd user-service && mvn spring-boot:run
cd product-service && mvn spring-boot:run
cd order-service && mvn spring-boot:run
cd payment-service && mvn spring-boot:run
cd gateway-service && mvn spring-boot:run

# 3. 启动前端
cd frontend && npm install && npm run dev
```

## 📡 API 接口

| 服务 | 路径前缀 | 主要接口 |
|------|---------|---------|
| 用户服务 | `/api/user/*` | 注册、登录、个人信息 |
| 商品服务 | `/api/product/*` | 商品CRUD、分类、库存扣减 |
| 订单服务 | `/api/order/*` | 下单、查询、取消 |
| 支付服务 | `/api/payment/*` | 创建支付 |

### 关键业务流程

```
下单流程:
  用户 → Gateway(JWT鉴权) → order-service
    ├── Feign → user-service (验证用户)
    ├── Feign → product-service (扣库存)
    └── Seata AT (分布式事务保证一致性)

容错机制:
  - Sentinel 限流保护 Gateway 层
  - order-service 调用 product-service 超时 → Sentinel 降级返回 "商品服务繁忙"
  - 订单Token防重复提交 → 幂等性保障
```

## 🛠️ 技术选型

| 层次 | 技术 |
|------|------|
| 后端框架 | Spring Boot 4.0 |
| 微服务框架 | Spring Cloud 2025 + Alibaba |
| 服务注册发现 | Nacos |
| API 网关 | Spring Cloud Gateway |
| 服务调用 | OpenFeign + LoadBalancer |
| 容错限流 | Sentinel |
| 分布式事务 | Seata (AT 模式) |
| ORM | MyBatis-Plus |
| 认证鉴权 | JWT |
| 数据库 | MySQL 8 |
| 容器化 | Docker + Docker Compose |
| 前端 | Vue 3 + Vite + Element Plus |

## 👥 团队成员

- **Person A**: 前端 + user-service + product-service
- **Person B**: 后端核心 + order-service + payment-service + gateway + DevOps

## 📝 Git 提交规范

- `feat:` 新功能
- `fix:` 修复
- `docs:` 文档更新
- `refactor:` 重构
