package com.mentorbridge.mentor.auth.dto;

import com.mentorbridge.mentor.user.Role;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class UserSummary {

    private UUID id;
    private String name;
    private String email;
    private Role role;
    private String mentorStatus;
    private boolean mentorProfileCreated;
}
