package com.mentorbridge.mentor.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface MentorProfileRepository extends JpaRepository<MentorProfile, UUID>, JpaSpecificationExecutor<MentorProfile> {
    long countByStatus(MentorStatus status);
}
