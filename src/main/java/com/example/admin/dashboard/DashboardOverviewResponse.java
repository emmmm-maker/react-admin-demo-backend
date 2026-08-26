package com.example.admin.dashboard;

import com.example.admin.ticket.TicketResponse;

import java.util.List;
import java.util.Map;

public record DashboardOverviewResponse(
        long totalTickets,
        long openTickets,
        long resolvedTickets,
        long urgentTickets,
        Map<String, Long> statusDistribution,
        List<TicketResponse> recentTickets
) {
}
