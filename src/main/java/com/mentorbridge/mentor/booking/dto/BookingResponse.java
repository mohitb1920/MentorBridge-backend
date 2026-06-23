package com.mentorbridge.mentor.booking.dto;

import com.mentorbridge.mentor.booking.BookingStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class BookingResponse {
    private UUID id;
    private UUID studentId;
    private String studentName;
    private UUID mentorId;
    private String mentorName;
    private String mentorJobTitle;
    private String mentorCompany;
    private String mentorImageUrl;
    private String topic;
    private String description;
    private LocalDateTime scheduledAt;
    private Integer durationMinutes;
    private BookingStatus status;
    private LocalDateTime createdAt;
}
