# Movie App Backend

一个用 Java + Spring Boot + MySQL 写的电影评分后端项目，前端需要单独开发。

前端 React 项目已经生成在：

[frontend](/Users/zhouchenyu/IdeaProjects/untitled/frontend)

## 功能

- 获取电影列表
- 获取单个电影详情
- 给电影打分
- 给电影写评论
- 数据持久化到本地 MySQL
- 提供可供前端单独调用的 REST API

## 运行前准备

1. 确保本地 MySQL 已启动。
2. 创建数据库：

```sql
CREATE DATABASE movie_app CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

或者直接执行脚本 [init.sql](/Users/zhouchenyu/IdeaProjects/untitled/database/init.sql)。

3. 修改 [application.properties](/Users/zhouchenyu/IdeaProjects/untitled/src/main/resources/application.properties) 里的账号密码：

```properties
spring.datasource.username=root
spring.datasource.password=123456
```

## 启动

```bash
mvn spring-boot:run
```

启动后服务地址：

```text
http://localhost:8080
```

## API

完整接口文档见：

[api.md](/Users/zhouchenyu/IdeaProjects/untitled/docs/api.md)

电影列表接口现在支持分页：

```text
GET /api/movies?page=0&size=6&keyword=
```

新增电影接口：

```text
POST /api/movies
```

默认允许的前端本地地址：

- `http://localhost:5173`
- `http://localhost:3000`

如果你的前端端口不同，修改 [application.properties](/Users/zhouchenyu/IdeaProjects/untitled/src/main/resources/application.properties) 中的 `app.cors.allowed-origins`

## React 前端

进入前端目录：

```bash
cd frontend
```

启动开发环境：

```bash
npm install
npm run dev
```

默认访问地址：

```text
http://localhost:5173
```

前端通过 Vite 代理把 `/api` 请求转发到后端 `http://localhost:8080`

## 打包

```bash
mvn package
java -jar target/movie-app-0.0.1-SNAPSHOT.jar
```
