package com.mentorbridge.mentor.admin.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AdminStatsResponse {
    private long studentCount;
    private long activeMentors;
    private long pendingApprovals;
}
