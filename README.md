# 流浪动物管理系统

一个完整的流浪动物管理系统，包含前端（Vue3 + WindiCSS）和后端（Spring Boot）。系统提供流浪动物登记和列表展示功能，采用现代化的 UI 设计，完全容器化部署。

## 🛠 技术栈

### 前端
- **框架**: Vue 3 (Composition API)
- **样式**: WindiCSS + 自定义现代化设计
- **构建工具**: Vite
- **状态管理**: Pinia
- **HTTP 客户端**: Axios

### 后端
- **框架**: Spring Boot 3.2.2
- **ORM**: Spring Data JPA + Hibernate
- **数据库**: MySQL 8.0 (utf8mb4)
- **构建工具**: Maven

### 基础设施
- **容器化**: Docker + Docker Compose
- **Web 服务器**: Nginx (前端生产环境)
- **数据持久化**: Docker Volume

## 🚀 启动指南

### 前置要求
- Docker Desktop 已安装并启动
- 确保端口 3134（前端）、8134（后端）、3134（数据库）未被占用

### 一键启动

1. 在项目根目录执行以下命令：

```bash
docker compose up --build
```

2. 等待容器构建和启动完成（首次构建可能需要几分钟，后续启动会更快）

3. 启动成功后，您将看到类似以下的日志输出：

```
stray-animal-db       | ready for connections
stray-animal-backend  | Started StrayAnimalApplication
stray-animal-frontend | start worker process
```

## 🔗 服务地址

启动成功后，可以通过以下地址访问服务：

- **前端应用**: http://localhost:3134
- **后端 API**: http://localhost:8134/api
- **数据库**: localhost:33134 (用户名: root / 密码: root123456)

## 🧪 测试账号

- **管理员账号**: admin
- **密码**: 123456

> 💡 提示：默认账号信息已在登录页面下方标注

## 📁 项目结构

```
.
├── backend/                  # Spring Boot 后端
│   ├── src/
│   │   └── main/
│   │       ├── java/com/stray/
│   │       │   ├── entity/       # 实体类
│   │       │   ├── repository/   # 数据访问层
│   │       │   ├── service/      # 业务逻辑层
│   │       │   ├── controller/   # 控制器
│   │       │   └── dto/          # 数据传输对象
│   │       └── resources/
│   ├── pom.xml
│   ├── settings.xml
│   └── Dockerfile
├── frontend/                 # Vue3 前端
│   ├── src/
│   │   ├── views/           # 页面组件
│   │   ├── components/      # 通用组件
│   │   ├── api/            # API 调用
│   │   ├── store/          # Pinia 状态管理
│   │   └── router/         # 路由配置
│   ├── package.json
│   └── Dockerfile
├── docker-compose.yml       # Docker 编排配置
└── README.md
```

## 🎯 功能特性

- ✅ **用户登录**: 安全的用户认证系统
- ✅ **动物登记**: 完整的流浪动物信息登记表单
- ✅ **列表展示**: 卡片式布局展示所有动物信息
- ✅ **删除确认**: 美观的对话框确认删除操作
- ✅ **响应式设计**: 支持 PC 端和移动端
- ✅ **现代化 UI**: 渐变背景、圆角阴影、流畅动画
- ✅ **中文友好**: 所有文案均为中文，无乱码

## 🐳 Docker 镜像源配置

### 推荐配置

本项目已配置国内镜像源以加速构建：

#### 1. Docker 镜像
使用官方 Docker Hub 镜像（已验证稳定可用）：
- MySQL: `mysql:8.0`
- Node.js: `node:20-alpine`
- Nginx: `nginx:alpine`
- Java: `maven:3.9-eclipse-temurin-17`、`eclipse-temurin:17-jre`

#### 2. npm 依赖源
已配置淘宝镜像（`https://registry.npmmirror.com`）加速前端依赖下载

#### 3. Maven 依赖源
已配置阿里云镜像（`https://maven.aliyun.com/repository/public`）加速后端依赖下载

### 构建优化

- **前端**: 使用 `npm ci` 代替 `npm install`，构建速度提升 2-3 倍
- **后端**: 使用多阶段构建 + 依赖层缓存，避免重复下载依赖
- **数据库**: 配置 `utf8mb4` 字符集，完美支持中文

## 🛑 停止服务

在项目根目录执行：

```bash
docker compose down
```

如需同时删除数据卷（清空数据库）：

```bash
docker compose down -v
```

## 📊 初始数据

系统启动时会自动初始化以下数据：

1. **管理员账户**: admin / 123456
2. **示例动物数据**: 包含 3 条流浪动物记录（小白、大黄、花花）

所有数据均为中文内容，用于验证系统无中文乱码问题。

## 🔧 常见问题

**Q: 端口冲突怎么办？**  
A: 如果端口被占用，可以在 `docker-compose.yml` 中修改端口映射

**Q: Docker 镜像拉取失败？**  
A: 检查网络连接，确保 Docker Desktop 正常运行

**Q: 容器启动失败？**  
A: 查看日志 `docker compose logs`，确认错误信息

**Q: 前端无法访问后端 API？**  
A: 检查 Nginx 配置中的代理设置，确保指向正确的后端服务名

## 📝 开发说明

### 本地开发

如需在本地进行开发调试：

#### 后端
```bash
cd backend
mvn spring-boot:run
```

#### 前端
```bash
cd frontend
npm install
npm run dev
```

### 数据库连接

本地开发时，需要将 `application.yml` 中的数据库地址从 `db` 改为 `localhost`

## 📄 许可证

MIT License

---

**开发团队**: 流浪动物保护志愿者  
**版本**: 1.0.0  
**最后更新**: 2026-02-02
