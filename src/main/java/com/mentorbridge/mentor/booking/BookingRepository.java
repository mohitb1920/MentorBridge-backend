package com.mentorbridge.mentor.booking;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {

    List<Booking> findByStudentIdOrderByScheduledAtDesc(UUID studentId);

    List<Booking> findByStudentIdAndStatusOrderByScheduledAtDesc(UUID studentId, BookingStatus status);

    List<Booking> findByMentorIdOrderByScheduledAtDesc(UUID mentorId);

    List<Booking> findByMentorIdAndStatusOrderByScheduledAtDesc(UUID mentorId, BookingStatus status);

    long countByMentorIdAndStatus(UUID mentorId, BookingStatus status);

    @Query("SELECT COUNT(DISTINCT b.student.id) FROM Booking b WHERE b.mentor.id = :mentorId AND b.status IN ('ACCEPTED', 'COMPLETED')")
    long countDistinctStudentsMentored(@Param("mentorId") UUID mentorId);

    Optional<Booking> findByIdAndMentorId(UUID id, UUID mentorId);

    Optional<Booking> findByIdAndStudentId(UUID id, UUID studentId);
}
