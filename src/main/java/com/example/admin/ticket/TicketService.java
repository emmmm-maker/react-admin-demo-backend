package com.example.admin.ticket;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Transactional(readOnly = true)
    public Page<Ticket> search(TicketStatus status, TicketPriority priority, String keyword, int page, int size) {
        int safePage = Math.max(page, 0);
        int safeSize = Math.min(Math.max(size, 1), 100);
        Pageable pageable = PageRequest.of(safePage, safeSize, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ticketRepository.search(status, priority, keyword == null ? "" : keyword.trim(), pageable);
    }

    @Transactional(readOnly = true)
    public Ticket get(Long id) {
        return ticketRepository.findById(id).orElseThrow(() -> new TicketNotFoundException(id));
    }

    @Transactional
    public Ticket create(TicketCreateRequest request) {
        Ticket ticket = new Ticket(request.title().trim(), request.description().trim(), request.category(),
                request.priority(), TicketStatus.TODO, request.reporter().trim(), trimToNull(request.assignee()));
        return ticketRepository.save(ticket);
    }

    @Transactional
    public Ticket update(Long id, TicketUpdateRequest request) {
        Ticket ticket = get(id);
        ticket.setTitle(request.title().trim());
        ticket.setDescription(request.description().trim());
        ticket.setCategory(request.category());
        ticket.setPriority(request.priority());
        ticket.setReporter(request.reporter().trim());
        ticket.setAssignee(trimToNull(request.assignee()));
        return ticketRepository.save(ticket);
    }

    @Transactional
    public Ticket updateStatus(Long id, TicketStatus status) {
        Ticket ticket = get(id);
        ticket.setStatus(status);
        return ticketRepository.save(ticket);
    }

    @Transactional
    public void delete(Long id) {
        Ticket ticket = get(id);
        ticketRepository.delete(ticket);
    }

    private String trimToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
