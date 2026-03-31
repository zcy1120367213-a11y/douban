# API 文档

Base URL:

```text
http://localhost:8080
```

所有接口都返回 `application/json`。

## 1. 获取电影列表

请求：

```http
GET /api/movies?page=0&size=6&keyword=
```

成功响应：

```json
{
  "content": [
    {
      "id": 1,
      "title": "霸王别姬",
      "originalTitle": "Farewell My Concubine",
      "genre": "剧情 / 爱情",
      "releaseYear": 1993,
      "posterUrl": "https://images.unsplash.com/...",
      "synopsis": "段小楼与程蝶衣跨越半个世纪的命运交错，折射出戏梦人生与时代洪流的拉扯。",
      "averageRating": 8.5,
      "reviewCount": 2
    }
  ],
  "page": 0,
  "size": 6,
  "keyword": "霸王",
  "totalElements": 12,
  "totalPages": 2,
  "first": true,
  "last": false
}
```

查询参数：

- `page`: 页码，从 `0` 开始
- `size`: 每页数量
- `keyword`: 可选，按中文名或原名模糊搜索

字段说明：

- `id`: 电影 ID
- `title`: 中文名
- `originalTitle`: 原名
- `genre`: 类型
- `releaseYear`: 上映年份
- `posterUrl`: 海报地址
- `synopsis`: 简介
- `averageRating`: 平均分，范围 `0.0 - 10.0`
- `reviewCount`: 评论数
- `content`: 当前页电影列表
- `keyword`: 当前查询关键词
- `totalElements`: 总电影数
- `totalPages`: 总页数
- `first`: 是否第一页
- `last`: 是否最后一页

## 2. 获取电影详情

请求：

```http
GET /api/movies/{id}
```

示例：

```http
GET /api/movies/1
```

成功响应：

```json
{
  "id": 1,
  "title": "霸王别姬",
  "originalTitle": "Farewell My Concubine",
  "director": "陈凯歌",
  "castMembers": "张国荣 / 张丰毅 / 巩俐",
  "genre": "剧情 / 爱情",
  "releaseYear": 1993,
  "region": "中国大陆 / 中国香港",
  "durationMinutes": 171,
  "synopsis": "段小楼与程蝶衣跨越半个世纪的命运交错，折射出戏梦人生与时代洪流的拉扯。",
  "posterUrl": "https://images.unsplash.com/...",
  "averageRating": 8.5,
  "reviewCount": 2,
  "reviews": [
    {
      "id": 5,
      "nickname": "阿周",
      "rating": 9,
      "content": "人物和时代关系写得很深。",
      "createdAt": "2026-03-30T11:45:12"
    }
  ]
}
```

字段说明：

- `director`: 导演
- `castMembers`: 主演信息
- `region`: 地区
- `durationMinutes`: 片长，单位分钟
- `reviews`: 评论列表，按创建时间倒序

`reviews` 子项字段：

- `id`: 评论 ID
- `nickname`: 评论人昵称
- `rating`: 评分，范围 `1 - 10`
- `content`: 评论内容
- `createdAt`: 创建时间，ISO-8601 格式

## 3. 提交评论

请求：

```http
POST /api/movies/{id}/reviews
Content-Type: application/json
```

示例：

```http
POST /api/movies/1/reviews
Content-Type: application/json
```

请求体：

```json
{
  "nickname": "阿周",
  "rating": 9,
  "content": "叙事和人物都很扎实。"
}
```

请求字段约束：

- `nickname`: 必填，最长 40 个字符
- `rating`: 必填，整数，范围 `1 - 10`
- `content`: 必填，最长 1000 个字符

成功响应：

状态码：

```text
201 Created
```

响应体：

```json
{
  "id": 8,
  "nickname": "阿周",
  "rating": 9,
  "content": "叙事和人物都很扎实。",
  "createdAt": "2026-03-30T11:48:03"
}
```

## 4. 新增电影

请求：

```http
POST /api/movies
Content-Type: application/json
```

请求体：

```json
{
  "title": "罗马",
  "originalTitle": "Roma",
  "director": "Alfonso Cuaron",
  "castMembers": "Yalitza Aparicio / Marina de Tavira",
  "genre": "剧情",
  "releaseYear": 2018,
  "region": "墨西哥 / 美国",
  "durationMinutes": 135,
  "synopsis": "一个中产家庭与女佣在时代动荡中的日常和裂痕。",
  "posterUrl": "https://example.com/roma.jpg"
}
```

成功响应：

状态码：

```text
201 Created
```

响应体：

```json
{
  "id": 13,
  "title": "罗马",
  "originalTitle": "Roma",
  "director": "Alfonso Cuaron",
  "castMembers": "Yalitza Aparicio / Marina de Tavira",
  "genre": "剧情",
  "releaseYear": 2018,
  "region": "墨西哥 / 美国",
  "durationMinutes": 135,
  "synopsis": "一个中产家庭与女佣在时代动荡中的日常和裂痕。",
  "posterUrl": "https://example.com/roma.jpg",
  "averageRating": 0.0,
  "reviewCount": 0,
  "reviews": []
}
```

请求字段约束：

- `title`: 必填，最长 120 个字符
- `originalTitle`: 必填，最长 120 个字符
- `director`: 必填，最长 80 个字符
- `castMembers`: 必填，最长 255 个字符
- `genre`: 必填，最长 50 个字符
- `releaseYear`: 必填，范围 `1888 - 2100`
- `region`: 必填，最长 50 个字符
- `durationMinutes`: 必填，范围 `1 - 600`
- `synopsis`: 必填，最长 1000 个字符
- `posterUrl`: 必填，最长 255 个字符

## 5. 错误响应

### 电影不存在

状态码：

```text
404 Not Found
```

响应体：

```json
{
  "timestamp": "2026-03-30T11:49:10.102",
  "status": 404,
  "error": "NOT_FOUND",
  "message": "电影不存在: 999"
}
```

### 参数校验失败

状态码：

```text
400 Bad Request
```

响应体：

```json
{
  "timestamp": "2026-03-30T11:50:21.233",
  "status": 400,
  "error": "VALIDATION_ERROR",
  "message": "请求参数不合法",
  "details": {
    "nickname": "请输入昵称",
    "rating": "评分最高 10 分"
  }
}
```

### 电影标题重复

状态码：

```text
409 Conflict
```

响应体：

```json
{
  "timestamp": "2026-03-31T11:52:21.233",
  "status": 409,
  "error": "CONFLICT",
  "message": "电影已存在: 罗马"
}
```

## 6. 前端联调说明

- 默认允许跨域的前端地址是 `http://localhost:5173` 和 `http://localhost:3000`
- 如果你的前端端口不同，修改 [application.properties](/Users/zhouchenyu/IdeaProjects/untitled/src/main/resources/application.properties) 中的 `app.cors.allowed-origins`
- 当前接口没有登录和鉴权，可以直接调用
