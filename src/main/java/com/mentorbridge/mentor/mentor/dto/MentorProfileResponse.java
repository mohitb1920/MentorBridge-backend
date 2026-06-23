package com.mentorbridge.mentor.mentor.dto;

import com.mentorbridge.mentor.user.MentorStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MentorProfileResponse {
    private MentorDetailResponse profile;
    private MentorStatus status;
    private boolean verified;
    private boolean profileComplete;
}
