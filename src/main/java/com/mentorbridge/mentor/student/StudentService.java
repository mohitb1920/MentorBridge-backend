package com.mentorbridge.mentor.student;

import com.mentorbridge.mentor.exception.ResourceNotFoundException;
import com.mentorbridge.mentor.mentor.MentorMapper;
import com.mentorbridge.mentor.mentor.dto.MentorListItemResponse;
import com.mentorbridge.mentor.student.dto.StudentProfileResponse;
import com.mentorbridge.mentor.student.dto.UpdateStudentProfileRequest;
import com.mentorbridge.mentor.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentProfileRepository studentProfileRepository;
    private final SavedMentorRepository savedMentorRepository;
    private final MentorProfileRepository mentorProfileRepository;
    private final MentorSpecialtyRepository specialtyRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public StudentProfileResponse getMyProfile(UUID userId) {
        StudentProfile profile = studentProfileRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found"));
        return toResponse(profile);
    }

    @Transactional
    public StudentProfileResponse updateMyProfile(UUID userId, UpdateStudentProfileRequest request) {
        StudentProfile profile = studentProfileRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found"));

        if (request.getEducationLevel() != null) {
            profile.setEducationLevel(request.getEducationLevel());
        }

        studentProfileRepository.save(profile);
        return toResponse(profile);
    }

    @Transactional(readOnly = true)
    public List<MentorListItemResponse> getSavedMentors(UUID studentId) {
        return savedMentorRepository.findByIdStudentIdOrderByCreatedAtDesc(studentId).stream()
                .map(saved -> {
                    UUID mentorId = saved.getId().getMentorId();
                    MentorProfile profile = mentorProfileRepository.findById(mentorId)
                            .orElseThrow(() -> new ResourceNotFoundException("Mentor not found"));
                    return MentorMapper.toListItem(profile, specialtyRepository.findByMentorId(mentorId));
                })
                .toList();
    }

    @Transactional
    public void saveMentor(UUID studentId, UUID mentorId) {
        userRepository.findById(mentorId)
                .filter(user -> user.getRole() == Role.MENTOR)
                .orElseThrow(() -> new ResourceNotFoundException("Mentor not found"));

        mentorProfileRepository.findById(mentorId)
                .filter(profile -> profile.getStatus() == MentorStatus.APPROVED)
                .orElseThrow(() -> new ResourceNotFoundException("Mentor not found"));

        if (!savedMentorRepository.existsByIdStudentIdAndIdMentorId(studentId, mentorId)) {
            savedMentorRepository.save(SavedMentor.builder()
                    .id(new SavedMentorId(studentId, mentorId))
                    .build());
        }
    }

    @Transactional
    public void unsaveMentor(UUID studentId, UUID mentorId) {
        savedMentorRepository.deleteByIdStudentIdAndIdMentorId(studentId, mentorId);
    }

    @Transactional(readOnly = true)
    public boolean isMentorSaved(UUID studentId, UUID mentorId) {
        return savedMentorRepository.existsByIdStudentIdAndIdMentorId(studentId, mentorId);
    }

    private StudentProfileResponse toResponse(StudentProfile profile) {
        return StudentProfileResponse.builder()
                .educationLevel(profile.getEducationLevel())
                .interests(Collections.emptyList())
                .build();
    }
}
