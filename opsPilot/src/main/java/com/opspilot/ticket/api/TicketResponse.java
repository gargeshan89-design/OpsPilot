package com.opspilot.ticket.api;

import com.opspilot.ticket.domain.*;
import java.util.UUID;
import java.time.Instant;

public record TicketResponse(UUID id, String title, String description, TicketStatus status, Priority priority,
        Instant createdAt) {
    
    static TicketResponse from(Ticket t) {
        return new TicketResponse(t.getId(), t.getTitle(), t.getDescription(), t.getStatus(), t.getPriority(),
                t.getCreatedAt());
    }
}
