# 工单运营台后端实施计划

## 目标

交付一个适合 React 初学者配套学习的 Spring Boot 工单运营台后端，包含可运行的 CRUD API、看板统计 API、接口文档和前端协作 PRD。

## 阶段

- [completed] 阶段 1：确定技术边界与领域模型
- [completed] 阶段 2：实现 Spring Boot 项目骨架、实体、仓储、服务和控制器
- [completed] 阶段 3：补齐异常处理、初始化数据、配置和文档
- [completed] 阶段 4：静态检查目录、关键文件和 git diff

## 决策

- Java 17 + Spring Boot 3.5.x + Maven。
- H2 文件数据库作为入门默认配置，后续可平滑切换 PostgreSQL。
- 业务主题为“工单运营台”，覆盖列表筛选、分页、详情、创建、编辑、状态流转和 dashboard 统计。
- DTO 使用 Java record，避免初学阶段引入 Lombok 魔法。

## 约束

- 不运行 dev/build/test 命令，遵循仓库 AGENTS.md。
- 不修改当前目录已有教程、findings.md、progress.md 和 task_plan.md。

## 错误记录

| 错误 | 尝试 | 处理 |
|---|---:|---|
| 暂无 | 0 | - |
