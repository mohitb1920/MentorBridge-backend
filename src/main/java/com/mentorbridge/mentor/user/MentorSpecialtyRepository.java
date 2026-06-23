package com.mentorbridge.mentor.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MentorSpecialtyRepository extends JpaRepository<MentorSpecialty, UUID> {
    List<MentorSpecialty> findByMentorId(UUID mentorId);
    void deleteByMentorId(UUID mentorId);
}
