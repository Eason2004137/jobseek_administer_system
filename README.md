# REMIND 说明文件（Spring Boot + Vue）

本文档用于快速提醒项目开发、联调、部署时的关键事项，避免遗漏。

## 1. 项目结构

- back：后端，Spring Boot 多模块 Maven 工程
  - fast-framework：基础公共模块
  - fast-system：系统业务模块
  - fast-server：启动模块（可执行 jar）
- front：前端，Vue3 + Vite + TypeScript

## 2. 技术与版本基线

- JDK：1.8（后端 pom 指定 java.version=1.8）
- Spring Boot：2.6.7
- MySQL：8.x
- Redis：6.x/7.x 均可（本地默认 6379）
- Node.js：建议 18.18.0（与现有文档一致）

## 3. 关键默认配置（联调必须知道）

后端配置位置：back/fast-server/src/main/resources/application.yml

- 服务端口：8080
- 后端上下文路径：/springboot7vyzg9
- Spring Profile：dev
- MySQL：
  - 库名：springboot7vYzg9
  - URL：jdbc:mysql://localhost:3306/springboot7vyzg9...
  - 用户名：root
  - 密码：512096gG
- Redis：localhost:6379，database=1

前端配置位置：front/vite.config.ts

- 开发端口：3000
- 代理前缀：/springboot7vyzg9
- 代理目标：http://127.0.0.1:8080/springboot7vyzg9

## 4. 首次启动顺序（推荐）

1. 启动 MySQL、Redis。
2. 创建数据库并导入 SQL：back/db/db.sql。
3. 启动后端：在 back 目录执行 mvn clean install，再运行 fast-server。
4. 启动前端：在 front 目录执行 npm install，再执行 npm run dev。
5. 浏览器访问前端地址：http://localhost:3000。

## 5. 常用命令

后端（在 back 目录）

- 全量构建：mvn clean install -DskipTests
- 仅启动服务模块：mvn -pl fast-server spring-boot:run

前端（在 front 目录）

- 安装依赖：npm install
- 本地开发：npm run dev
- 生产构建：npm run build
- 预览构建：npm run preview

## 6. 默认账号提醒

数据库初始化数据中存在管理员账号：

- 用户名：admin
- 密码字段为 bcrypt 密文（见 back/db/db.sql 中 sys_user 初始化记录）

如果无法登录，请按以下顺序排查：

1. 确认是否已完整导入 back/db/db.sql。
2. 确认 OAuth 客户端表 sys_oauth_client 已有 web/123456 初始化数据。
3. 检查后端日志是否有认证或密码编码器不匹配异常。

## 7. 接口与日志

- 接口基础前缀：http://127.0.0.1:8080/springboot7vyzg9
- API 文档（若启用）：http://127.0.0.1:8080/springboot7vyzg9/doc.html
- 日志目录：后端运行目录下 logs（logback-spring.xml 中 logging.path=logs）

## 8. 高风险易错点（重点提醒）

1. 前后端上下文路径必须一致：都应使用 /springboot7vyzg9。
2. MySQL 库名大小写在不同系统下可能导致问题，建议统一使用小写 springboot7vyzg9。
3. application.yml 中数据库账号密码为示例值，生产环境必须改为安全配置。
4. 不要直接把开发环境的 Redis/MySQL 凭据提交到公共仓库。

## 9. 发布前检查清单

- 已切换 profile 到 test 或 prod（避免 dev 配置上线）。
- 已替换数据库、Redis、OAuth 等敏感配置。
- 前端构建产物已验证路由与静态资源可正常加载。
- 已验证关键业务流程：登录、权限、菜单、字典、岗位/角色/用户管理。

---

如果后续你希望，我可以再补一版“极简部署手册”（Nginx + Jar + Systemd）放到同目录，作为生产部署模板。
