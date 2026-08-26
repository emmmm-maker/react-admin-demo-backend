# 工单运营台后端

这是一个给 React 初学者配套使用的 Spring Boot REST API 示例。前端可以围绕“工单列表 + 新建/编辑表单 + 详情抽屉 + 数据看板”练习完整的后台管理开发流程。

## 技术栈

- Java 17
- Spring Boot 3.5
- Spring Web、Validation、Data JPA
- H2 文件数据库（首次学习零配置）
- springdoc-openapi（可选的 Swagger UI）

## 启动前提

需要本机安装 JDK 17+ 和 Maven 3.9+。在当前目录执行：

```bash
mvn spring-boot:run
```

启动后：

- API 根路径：`http://localhost:8080/api`
- Swagger UI：`http://localhost:8080/swagger-ui.html`
- H2 控制台：`http://localhost:8080/h2-console`
- H2 JDBC URL：`jdbc:h2:file:./data/admin-db`

> 本仓库遵循练习项目约束，交付时没有在本环境执行启动、构建或测试命令。请在你的本机按 JDK/Maven 实际版本运行。

## 推荐 React 学习顺序

1. 先请求 `GET /dashboard/overview`，完成统计卡片和最近工单。
2. 再请求 `GET /tickets`，完成分页、关键字、状态和优先级筛选。
3. 用 `POST /tickets` 完成新建表单，再用 `PUT` 完成编辑。
4. 用 `PATCH /tickets/{id}/status` 做列表中的快速状态流转。
5. 最后补充详情、删除确认、错误提示和空状态。

完整字段、请求体和错误码见 `docs/API.md`；页面范围和验收标准见 `docs/PRD.md`。
