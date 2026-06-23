package com.mentorbridge.mentor.booking.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class CreateBookingRequest {

    @NotNull(message = "Mentor ID is required")
    private UUID mentorId;

    @NotBlank(message = "Topic is required")
    private String topic;

    private String description;

    @NotNull(message = "Scheduled time is required")
    @Future(message = "Scheduled time must be in the future")
    private LocalDateTime scheduledAt;

    private Integer durationMinutes;
}
