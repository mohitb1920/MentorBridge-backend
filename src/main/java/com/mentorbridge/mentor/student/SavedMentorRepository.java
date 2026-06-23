package com.mentorbridge.mentor.student;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SavedMentorRepository extends JpaRepository<SavedMentor, SavedMentorId> {
    List<SavedMentor> findByIdStudentIdOrderByCreatedAtDesc(UUID studentId);
    boolean existsByIdStudentIdAndIdMentorId(UUID studentId, UUID mentorId);
    void deleteByIdStudentIdAndIdMentorId(UUID studentId, UUID mentorId);
}
