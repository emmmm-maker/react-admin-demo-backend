package com.example.admin.ticket;

import jakarta.validation.constraints.NotNull;

public record TicketStatusRequest(@NotNull(message = "状态不能为空") TicketStatus status) {
}
