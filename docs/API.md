# 工单运营台 API 文档

## 1. 约定

- Base URL：`http://localhost:8080/api`
- Content-Type：`application/json`
- 分页参数从 0 开始，`size` 服务端限制为 1～100。
- 枚举值使用大写英文：`TODO`、`IN_PROGRESS`、`RESOLVED`、`CLOSED`。
- 时间字段为 ISO-8601 的本地日期时间，例如 `2026-08-26T10:30:00`。

## 2. 枚举

| 字段 | 可选值 | 前端展示建议 |
|---|---|---|
| `status` | `TODO` / `IN_PROGRESS` / `RESOLVED` / `CLOSED` | 待处理 / 处理中 / 已解决 / 已关闭 |
| `priority` | `LOW` / `MEDIUM` / `HIGH` / `URGENT` | 低 / 中 / 高 / 紧急 |
| `category` | `PRODUCT` / `TECHNICAL` / `ACCOUNT` / `OPERATION` / `DATA` | 产品 / 技术 / 账号 / 运营 / 数据 |

## 3. 工单接口

### GET `/tickets`

查询工单列表。

查询参数：

| 参数 | 类型 | 必填 | 默认值 | 说明 |
|---|---|---:|---:|---|
| `status` | enum | 否 | - | 按状态筛选 |
| `priority` | enum | 否 | - | 按优先级筛选 |
| `keyword` | string | 否 | `""` | 匹配标题或描述 |
| `page` | number | 否 | `0` | 页码，从 0 开始 |
| `size` | number | 否 | `10` | 每页数量，最大 100 |

响应 `200`：

```json
{
  "content": [
    {
      "id": 1,
      "title": "导出报表时提示超时",
      "description": "运营同学导出本月订单报表，等待超过 30 秒后页面报错。",
      "category": "TECHNICAL",
      "priority": "HIGH",
      "status": "IN_PROGRESS",
      "reporter": "林晓晓",
      "assignee": "陈默",
      "createdAt": "2026-08-26T10:30:00",
      "updatedAt": "2026-08-26T10:30:00"
    }
  ],
  "page": 0,
  "size": 10,
  "totalElements": 8,
  "totalPages": 1
}
```

### GET `/tickets/{id}`

查询工单详情。不存在时返回 `404 TICKET_NOT_FOUND`。

### POST `/tickets`

创建工单，创建后的状态固定为 `TODO`。

请求体：

```json
{
  "title": "订单详情打开缓慢",
  "description": "进入订单详情后首屏超过 4 秒才完成渲染。",
  "category": "TECHNICAL",
  "priority": "HIGH",
  "reporter": "林晓晓",
  "assignee": "陈默"
}
```

响应：`201`，返回完整的工单对象。

### PUT `/tickets/{id}`

完整更新工单基础信息，不改变当前状态。请求体字段与 POST 相同，响应 `200`。

### PATCH `/tickets/{id}/status`

快速更新工单状态。

请求体：

```json
{ "status": "RESOLVED" }
```

响应：`200`，返回更新后的完整工单对象。

### DELETE `/tickets/{id}`

删除工单。成功返回 `204 No Content`。

## 4. 看板接口

### GET `/dashboard/overview`

返回首页统计卡片、状态分布和最近 5 条工单。

```json
{
  "totalTickets": 8,
  "openTickets": 4,
  "resolvedTickets": 3,
  "urgentTickets": 1,
  "statusDistribution": {
    "TODO": 3,
    "IN_PROGRESS": 2,
    "RESOLVED": 2,
    "CLOSED": 1
  },
  "recentTickets": []
}
```

## 5. 统一错误格式

```json
{
  "code": "VALIDATION_ERROR",
  "message": "请求参数校验失败",
  "details": { "title": "标题不能为空" },
  "timestamp": "2026-08-26T10:30:00"
}
```

常见错误码：

| HTTP | code | 前端处理建议 |
|---:|---|---|
| 400 | `VALIDATION_ERROR` | 显示字段级校验信息 |
| 400 | `BAD_REQUEST` | 显示请求错误提示 |
| 404 | `TICKET_NOT_FOUND` | 返回列表并提示数据不存在 |
| 500 | `INTERNAL_ERROR` | 显示重试提示，不展示服务端细节 |

## 6. Swagger

启动后可访问 `/swagger-ui.html` 查看自动生成的 OpenAPI 页面；Markdown 文档用于学习和前端接口封装，Swagger 用于交互式试请求。
