package com.mentorbridge.mentor.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AvailabilitySlotRepository extends JpaRepository<AvailabilitySlot, UUID> {
    List<AvailabilitySlot> findByMentorIdOrderByDayOfWeekAsc(UUID mentorId);
    void deleteByMentorId(UUID mentorId);
}
