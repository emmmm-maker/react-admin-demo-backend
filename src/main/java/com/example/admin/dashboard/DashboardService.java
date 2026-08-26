package com.example.admin.dashboard;

import com.example.admin.ticket.TicketPriority;
import com.example.admin.ticket.TicketRepository;
import com.example.admin.ticket.TicketResponse;
import com.example.admin.ticket.TicketStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final TicketRepository ticketRepository;

    public DashboardService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Transactional(readOnly = true)
    public DashboardOverviewResponse overview() {
        long total = ticketRepository.count();
        long open = ticketRepository.countByStatus(TicketStatus.TODO)
                + ticketRepository.countByStatus(TicketStatus.IN_PROGRESS);
        long resolved = ticketRepository.countByStatus(TicketStatus.RESOLVED)
                + ticketRepository.countByStatus(TicketStatus.CLOSED);
        long urgent = ticketRepository.countByPriority(TicketPriority.URGENT);

        Map<String, Long> distribution = new LinkedHashMap<>();
        Arrays.stream(TicketStatus.values()).forEach(status ->
                distribution.put(status.name(), ticketRepository.countByStatus(status)));

        return new DashboardOverviewResponse(total, open, resolved, urgent, distribution,
                ticketRepository.findTop5ByOrderByCreatedAtDesc().stream().map(TicketResponse::from).toList());
    }
}
