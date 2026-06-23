package com.mentorbridge.mentor.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CareerTimelineRepository extends JpaRepository<CareerTimeline, UUID> {
    List<CareerTimeline> findByMentorIdOrderBySortOrderAsc(UUID mentorId);
    void deleteByMentorId(UUID mentorId);
}
