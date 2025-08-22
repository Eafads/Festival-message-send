# 传统节日问候助手项目

这是一个帮助用户在重要节日向亲朋好友发送问候的Web应用。

## 项目结构

```
projectbegin/
├── backend/              # 后端服务 (Spring Boot)
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/festival/greeting/
│   │   │   │   ├── controller/     # REST控制器
│   │   │   │   ├── entity/         # 实体类
│   │   │   │   ├── repository/     # 数据访问层
│   │   │   │   ├── service/        # 业务逻辑层
│   │   │   │   ├── dto/            # 数据传输对象
│   │   │   │   ├── security/       # 安全配置
│   │   │   │   └── config/         # 配置类
│   │   │   └── resources/          # 配置文件
│   │   └── test/                   # 测试代码
│   └── pom.xml                     # Maven配置
├── frontend/             # 前端应用 (Vue 3)
│   ├── src/
│   │   ├── assets/                 # 静态资源
│   │   ├── components/             # 可复用组件
│   │   ├── views/                  # 页面视图
│   │   ├── router/                 # 路由配置
│   │   ├── store/                  # 状态管理
│   │   ├── services/               # API服务
│   │   └── utils/                  # 工具函数
│   ├── public/                     # 公共资源
│   └── package.json                # npm配置
└── plan/                 # 项目计划文档
    ├── 00_project_overview.md
    ├── 01_project_requirements.md
    ├── 02_api_documentation.md
    └── 03_development_process.md
```

## 技术栈

### 后端
- Spring Boot 3.1.0
- Spring Security (JWT认证)
- Spring Data JPA
- MySQL 8.0
- Java 17

### 前端
- Vue 3 (Composition API)
- TypeScript
- Vite
- Tailwind CSS
- Vue Router
- Pinia (状态管理)
- Axios (HTTP客户端)

## 快速开始

### 后端服务

1. 确保已安装Java 17和Maven
2. 进入backend目录:
   ```bash
   cd backend
   ```
3. 编译项目:
   ```bash
   mvn clean package
   ```
4. 运行应用:
   ```bash
   mvn spring-boot:run
   ```
5. 后端服务将在 http://localhost:8080 启动

### 前端应用

1. 确保已安装Node.js (版本16+)和npm
2. 进入frontend目录:
   ```bash
   cd frontend
   ```
3. 安装依赖:
   ```bash
   npm install
   ```
4. 启动开发服务器:
   ```bash
   npm run dev
   ```
5. 前端应用将在 http://localhost:3000 启动

## 功能模块

### 1. 用户管理
- 用户注册和登录
- JWT Token认证
- 用户资料管理
- 密码修改

### 2. 节日管理
- 节日数据展示
- 节日创建、更新、删除
- 节日搜索和过滤
- 循环节日支持

### 3. 好友管理
- 好友添加、编辑、删除
- 好友分组管理
- 好友信息存储
- 好友收藏标记

### 4. 问候模板
- 问候模板创建、管理
- 模板分类和风格
- 模板与节日关联
- 模板内容自定义

### 5. 邮件服务
- 用户注册确认邮件
- 节日提醒邮件
- 基于用户设置的定时发送
- 包含问候模板的邮件内容

## API文档

API文档可在后端服务启动后访问:
- Swagger UI: http://localhost:8080/swagger-ui.html

## 开发指南

### 代码规范
- 后端遵循Java编码规范
- 前端遵循Vue和TypeScript编码规范
- 使用有意义的变量和函数命名
- 添加必要的注释和文档

### 测试
- 单元测试覆盖率不低于80%
- 集成测试覆盖核心业务逻辑
- 端到端测试验证用户流程

### 部署
- 后端: 打包为JAR文件部署
- 前端: 构建为静态文件部署
- 数据库: MySQL 8.0
- 反向代理: Nginx

## 项目文档

详细的需求分析、API设计和开发流程请参考`plan`目录下的文档:
1. [项目概览](plan/00_project_overview.md)
2. [项目需求文档](plan/01_project_requirements.md)
3. [API接口文档](plan/02_api_documentation.md)
4. [开发流程文档](plan/03_development_process.md)