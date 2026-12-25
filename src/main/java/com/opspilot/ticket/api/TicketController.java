package com.opspilot.ticket.api;

import java.net.URI;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import com.opspilot.ticket.application.TicketService;
import com.opspilot.ticket.domain.Ticket;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("api/v1/tickets")
@RequiredArgsConstructor
public class TicketController {
    
    private final TicketService ticketService;

    // Temporary until Spring Security provides the real tenant
    private static final UUID tenantId = UUID.fromString("00000000-0000-0000-0000-000000000001");


    @PostMapping
    ResponseEntity<TicketResponse> create(@Valid @RequestBody CreateTicketRequest requestBody) {

        Ticket ticket = ticketService.create(tenantId, requestBody.title(), requestBody.description(),
                requestBody.priority());

        return ResponseEntity
                .created(URI.create("/api/v1/tickets/" + ticket.getId())).body(TicketResponse.from(ticket));

    }
    
    @GetMapping("/{Id}")
    TicketResponse get(@PathVariable("Id") UUID Id) {
    
        return TicketResponse.from(ticketService.get(Id, tenantId));
    }


}
