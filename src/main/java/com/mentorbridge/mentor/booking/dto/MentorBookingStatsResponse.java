package com.mentorbridge.mentor.booking.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MentorBookingStatsResponse {
    private long sessionsCompleted;
    private long pendingRequests;
    private long studentsMentored;
}
