package com.opspilot.ticket.infrastructure;

import com.opspilot.ticket.domain.*;
import java.util.UUID;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, UUID> {
    
    Optional<Ticket> findByIdAndTenantId(UUID id,UUID tenantId);
}
