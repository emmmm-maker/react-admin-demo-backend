# 调研与发现

- 当前工作区只有 React/TypeScript 教程文档，没有现成 Java 工程或 package.json。
- 已通过 Spring 官方文档入口确认 Spring Boot 系统要求文档可访问（HTTP 200）。
- 已通过 Spring Data 官方参考入口确认 JPA 文档可访问（HTTP 200）。
- 为便于 React 学习，API 采用资源化 REST 路径，统一返回 JSON，列表支持 page/size/status/priority/keyword。
- 初始数据使用 DataInitializer 写入 8 条工单，前端启动后即可展示页面，不依赖手工 SQL。
