package com.example.admin.ticket;

import org.springframework.data.domain.Page;

import java.util.List;

public record TicketPageResponse(
        List<TicketResponse> content,
        int page,
        int size,
        long totalElements,
        int totalPages
) {
    public static TicketPageResponse from(Page<Ticket> result) {
        return new TicketPageResponse(result.getContent().stream().map(TicketResponse::from).toList(),
                result.getNumber(), result.getSize(), result.getTotalElements(), result.getTotalPages());
    }
}
