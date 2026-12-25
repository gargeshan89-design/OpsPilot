package com.opspilot.ticket.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.*;


@Entity
@Table(name = "ticket")
@Getter
@NoArgsConstructor(access=AccessLevel.PROTECTED)
public class Ticket {
    @Id
    private UUID id;
    @Column(name="tenant_id",nullable = false,updatable=false)
    private UUID tenantId;

    private String description;
    private String title;
    
    @Enumerated(EnumType.STRING)
    private TicketStatus status;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Version
    private Long version;

    @Column(name="created_at",updatable = false)
    private Instant createdAt;

    public static Ticket open(UUID tenantId, String description, String title, Priority priority) {

        Ticket ticket = new Ticket();

        ticket.id = UUID.randomUUID();
        ticket.tenantId = tenantId;
        ticket.description = description;
        ticket.title = title;
        ticket.status = TicketStatus.NEW;
        ticket.priority = priority;
        ticket.createdAt = Instant.now();
        return ticket;
    }
    
}
