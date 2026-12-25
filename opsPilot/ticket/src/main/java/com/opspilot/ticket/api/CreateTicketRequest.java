package com.opspilot.ticket.api;

import jakarta.validation.constraints.*;
import com.opspilot.ticket.domain.Priority;

public record CreateTicketRequest
(@NotBlank @Size(max = 200) String title,
        @Size(max = 4000) String description,
        @NotNull Priority priority) {}
