package com.mentorbridge.mentor.mentor;

import com.mentorbridge.mentor.common.PageResponse;
import com.mentorbridge.mentor.exception.ResourceNotFoundException;
import com.mentorbridge.mentor.mentor.dto.*;
import com.mentorbridge.mentor.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MentorService {

    private final MentorProfileRepository mentorProfileRepository;
    private final MentorSpecialtyRepository specialtyRepository;
    private final MentorSkillRepository skillRepository;
    private final MentorIndustryRepository industryRepository;
    private final CareerTimelineRepository timelineRepository;
    private final AvailabilitySlotRepository availabilitySlotRepository;

    @Transactional(readOnly = true)
    public PageResponse<MentorListItemResponse> listMentors(
            String search,
            String field,
            String company,
            Integer minExp,
            Integer maxExp,
            int page,
            int size) {

        Specification<MentorProfile> spec = Specification
                .where(MentorProfileSpecifications.isApproved())
                .and(MentorProfileSpecifications.hasJobTitle())
                .and(MentorProfileSpecifications.search(search))
                .and(MentorProfileSpecifications.fieldEquals(field))
                .and(MentorProfileSpecifications.companyEquals(company))
                .and(MentorProfileSpecifications.minExperience(minExp))
                .and(MentorProfileSpecifications.maxExperience(maxExp));

        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "rating"));
        Page<MentorProfile> result = mentorProfileRepository.findAll(spec, pageable);

        List<MentorListItemResponse> content = result.getContent().stream()
                .map(profile -> MentorMapper.toListItem(
                        profile,
                        specialtyRepository.findByMentorId(profile.getUserId())))
                .toList();

        return PageResponse.<MentorListItemResponse>builder()
                .content(content)
                .page(result.getNumber())
                .size(result.getSize())
                .totalElements(result.getTotalElements())
                .totalPages(result.getTotalPages())
                .build();
    }

    @Transactional(readOnly = true)
    public List<MentorListItemResponse> getFeatured() {
        Specification<MentorProfile> spec = Specification
                .where(MentorProfileSpecifications.isApproved())
                .and(MentorProfileSpecifications.hasJobTitle())
                .and((root, query, cb) -> cb.isTrue(root.get("verified")));

        Pageable pageable = PageRequest.of(0, 4, Sort.by(Sort.Direction.DESC, "rating"));
        return mentorProfileRepository.findAll(spec, pageable).getContent().stream()
                .map(profile -> MentorMapper.toListItem(
                        profile,
                        specialtyRepository.findByMentorId(profile.getUserId())))
                .toList();
    }

    @Transactional(readOnly = true)
    public MentorDetailResponse getMentorById(UUID id) {
        MentorProfile profile = findApprovedProfileOrThrow(id);
        return buildDetail(profile);
    }

    @Transactional(readOnly = true)
    public MentorProfileResponse getMyProfile(UUID userId) {
        MentorProfile profile = mentorProfileRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Mentor profile not found"));

        MentorDetailResponse detail = buildDetail(profile);
        return MentorProfileResponse.builder()
                .profile(detail)
                .status(profile.getStatus())
                .verified(profile.getVerified())
                .profileComplete(MentorMapper.isProfileComplete(profile))
                .build();
    }

    @Transactional
    public MentorProfileResponse submitProfile(UUID userId, MentorProfileRequest request) {
        MentorProfile profile = mentorProfileRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Mentor profile not found"));

        profile.setJobTitle(request.getJobTitle());
        profile.setCompany(request.getCompany());
        profile.setExperienceYears(request.getExperienceYears());
        profile.setField(request.getField());
        profile.setCollege(request.getCollege());
        profile.setDegree(request.getDegree());
        profile.setLinkedin(request.getLinkedin());
        profile.setCareerStory(request.getCareerStory());
        profile.setWhyMentor(request.getWhyMentor());
        profile.setBio(request.getBio());
        profile.setImageUrl(request.getImageUrl());

        if (profile.getStatus() != MentorStatus.APPROVED) {
            profile.setStatus(MentorStatus.PENDING);
            profile.setVerified(false);
        }

        mentorProfileRepository.save(profile);
        saveRelatedData(userId, request);

        return getMyProfile(userId);
    }

    private MentorProfile findApprovedProfileOrThrow(UUID id) {
        MentorProfile profile = mentorProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mentor not found"));

        if (profile.getStatus() != MentorStatus.APPROVED || profile.getJobTitle() == null) {
            throw new ResourceNotFoundException("Mentor not found");
        }
        return profile;
    }

    private MentorDetailResponse buildDetail(MentorProfile profile) {
        UUID mentorId = profile.getUserId();
        return MentorMapper.toDetail(
                profile,
                specialtyRepository.findByMentorId(mentorId),
                skillRepository.findByMentorId(mentorId),
                industryRepository.findByMentorId(mentorId),
                timelineRepository.findByMentorIdOrderBySortOrderAsc(mentorId),
                availabilitySlotRepository.findByMentorIdOrderByDayOfWeekAsc(mentorId)
        );
    }

    private void saveRelatedData(UUID mentorId, MentorProfileRequest request) {
        specialtyRepository.deleteByMentorId(mentorId);
        skillRepository.deleteByMentorId(mentorId);
        industryRepository.deleteByMentorId(mentorId);
        timelineRepository.deleteByMentorId(mentorId);
        availabilitySlotRepository.deleteByMentorId(mentorId);

        if (request.getSpecialties() != null) {
            request.getSpecialties().stream()
                    .filter(s -> s != null && !s.isBlank())
                    .forEach(specialty -> specialtyRepository.save(MentorSpecialty.builder()
                            .mentorId(mentorId)
                            .specialty(specialty.trim())
                            .build()));
        }

        if (request.getSkills() != null) {
            request.getSkills().stream()
                    .filter(s -> s != null && !s.isBlank())
                    .forEach(skill -> skillRepository.save(MentorSkill.builder()
                            .mentorId(mentorId)
                            .skill(skill.trim())
                            .build()));
        }

        if (request.getIndustries() != null) {
            request.getIndustries().stream()
                    .filter(i -> i != null && !i.isBlank())
                    .forEach(industry -> industryRepository.save(MentorIndustry.builder()
                            .mentorId(mentorId)
                            .industry(industry.trim())
                            .build()));
        }

        if (request.getTimeline() != null) {
            int index = 0;
            for (MentorProfileRequest.TimelineEntry entry : request.getTimeline()) {
                if (entry.getTitle() == null || entry.getTitle().isBlank()) {
                    continue;
                }
                timelineRepository.save(CareerTimeline.builder()
                        .mentorId(mentorId)
                        .year(entry.getYear())
                        .title(entry.getTitle())
                        .org(entry.getOrg())
                        .type(entry.getType() != null ? entry.getType() : TimelineType.WORK)
                        .sortOrder(entry.getSortOrder() != null ? entry.getSortOrder() : index++)
                        .build());
            }
        }

        if (request.getAvailability() != null) {
            request.getAvailability().stream()
                    .filter(a -> a.getDay() != null && !a.getDay().isBlank())
                    .forEach(slot -> availabilitySlotRepository.save(AvailabilitySlot.builder()
                            .mentorId(mentorId)
                            .dayOfWeek(slot.getDay())
                            .slotCount(slot.getSlots() != null ? slot.getSlots() : 0)
                            .build()));
        }
    }
}
