package com.opspilot.ticket.application;

import com.opspilot.ticket.domain.Ticket;
import com.opspilot.ticket.domain.*;
import com.opspilot.ticket.domain.TicketNotFoundException;
import com.opspilot.ticket.infrastructure.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketService{

private final TicketRepository repository;

@Transactional
public Ticket create(UUID tenantId, String title, String description, Priority priority){

    return repository.save(Ticket.open(tenantId,title,description,priority));
}

@Transactional(readOnly=true)
public Ticket get(UUID id, UUID tenantId){

    return repository.findByIdAndTenantId(id,tenantId).
    orElseThrow(()->new TicketNotFoundException(id));
}

}