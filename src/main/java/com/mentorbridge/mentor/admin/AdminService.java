package com.mentorbridge.mentor.admin;

import com.mentorbridge.mentor.admin.dto.AdminStatsResponse;
import com.mentorbridge.mentor.admin.dto.PendingMentorResponse;
import com.mentorbridge.mentor.exception.ResourceNotFoundException;
import com.mentorbridge.mentor.mentor.dto.MentorDetailResponse;
import com.mentorbridge.mentor.mentor.dto.MentorProfileResponse;
import com.mentorbridge.mentor.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final MentorProfileRepository mentorProfileRepository;

    @Transactional(readOnly = true)
    public AdminStatsResponse getStats() {
        return AdminStatsResponse.builder()
                .studentCount(userRepository.countByRole(Role.STUDENT))
                .activeMentors(mentorProfileRepository.countByStatus(MentorStatus.APPROVED))
                .pendingApprovals(mentorProfileRepository.countByStatus(MentorStatus.PENDING))
                .build();
    }

    @Transactional(readOnly = true)
    public List<PendingMentorResponse> getPendingMentors() {
        Specification<MentorProfile> spec = Specification.<MentorProfile>where(
                        (root, query, cb) -> cb.equal(root.get("status"), MentorStatus.PENDING))
                .and((root, query, cb) -> cb.isNotNull(root.get("jobTitle")));

        return mentorProfileRepository.findAll(spec).stream()
                .map(profile -> PendingMentorResponse.builder()
                        .id(profile.getUserId())
                        .name(profile.getUser().getName())
                        .email(profile.getUser().getEmail())
                        .jobTitle(profile.getJobTitle())
                        .company(profile.getCompany())
                        .experienceYears(profile.getExperienceYears())
                        .field(profile.getField())
                        .status(profile.getStatus())
                        .createdAt(profile.getUser().getCreatedAt())
                        .build())
                .toList();
    }

    @Transactional
    public MentorProfileResponse approveMentor(UUID mentorId) {
        MentorProfile profile = findMentorProfile(mentorId);
        profile.setStatus(MentorStatus.APPROVED);
        profile.setVerified(true);
        mentorProfileRepository.save(profile);
        return toProfileResponse(profile);
    }

    @Transactional
    public MentorProfileResponse rejectMentor(UUID mentorId) {
        MentorProfile profile = findMentorProfile(mentorId);
        profile.setStatus(MentorStatus.REJECTED);
        profile.setVerified(false);
        mentorProfileRepository.save(profile);
        return toProfileResponse(profile);
    }

    private MentorProfile findMentorProfile(UUID mentorId) {
        return mentorProfileRepository.findById(mentorId)
                .orElseThrow(() -> new ResourceNotFoundException("Mentor not found"));
    }

    private MentorProfileResponse toProfileResponse(MentorProfile profile) {
        return MentorProfileResponse.builder()
                .status(profile.getStatus())
                .verified(profile.getVerified())
                .profileComplete(profile.getJobTitle() != null)
                .profile(MentorDetailResponse.builder()
                        .id(profile.getUserId())
                        .name(profile.getUser().getName())
                        .jobTitle(profile.getJobTitle())
                        .company(profile.getCompany())
                        .experienceYears(profile.getExperienceYears())
                        .field(profile.getField())
                        .status(profile.getStatus())
                        .verified(profile.getVerified())
                        .build())
                .build();
    }
}
