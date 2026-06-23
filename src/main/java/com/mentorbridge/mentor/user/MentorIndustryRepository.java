package com.mentorbridge.mentor.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MentorIndustryRepository extends JpaRepository<MentorIndustry, UUID> {
    List<MentorIndustry> findByMentorId(UUID mentorId);
    void deleteByMentorId(UUID mentorId);
}
