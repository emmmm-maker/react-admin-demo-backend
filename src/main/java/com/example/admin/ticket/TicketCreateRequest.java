package com.example.admin.ticket;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TicketCreateRequest(
        @NotBlank(message = "标题不能为空")
        @Size(max = 120, message = "标题不能超过 120 个字符")
        String title,
        @NotBlank(message = "描述不能为空")
        @Size(max = 2000, message = "描述不能超过 2000 个字符")
        String description,
        @NotNull(message = "请选择工单分类")
        TicketCategory category,
        @NotNull(message = "请选择优先级")
        TicketPriority priority,
        @NotBlank(message = "提报人不能为空")
        @Size(max = 80, message = "提报人不能超过 80 个字符")
        String reporter,
        @Size(max = 80, message = "处理人不能超过 80 个字符")
        String assignee
) {
}
