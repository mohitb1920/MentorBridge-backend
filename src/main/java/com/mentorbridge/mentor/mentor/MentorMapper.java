package com.mentorbridge.mentor.mentor;

import com.mentorbridge.mentor.mentor.dto.MentorDetailResponse;
import com.mentorbridge.mentor.mentor.dto.MentorListItemResponse;
import com.mentorbridge.mentor.user.*;

import java.util.List;

public final class MentorMapper {

    private MentorMapper() {
    }

    public static MentorListItemResponse toListItem(
            MentorProfile profile,
            List<MentorSpecialty> specialties) {
        return MentorListItemResponse.builder()
                .id(profile.getUserId())
                .name(profile.getUser().getName())
                .jobTitle(profile.getJobTitle())
                .company(profile.getCompany())
                .experienceYears(profile.getExperienceYears())
                .field(profile.getField())
                .college(profile.getCollege())
                .verified(profile.getVerified())
                .imageUrl(profile.getImageUrl())
                .specialties(specialties.stream().map(MentorSpecialty::getSpecialty).toList())
                .rating(profile.getRating())
                .build();
    }

    public static MentorDetailResponse toDetail(
            MentorProfile profile,
            List<MentorSpecialty> specialties,
            List<MentorSkill> skills,
            List<MentorIndustry> industries,
            List<CareerTimeline> timeline,
            List<AvailabilitySlot> availability) {
        return MentorDetailResponse.builder()
                .id(profile.getUserId())
                .name(profile.getUser().getName())
                .jobTitle(profile.getJobTitle())
                .company(profile.getCompany())
                .experienceYears(profile.getExperienceYears())
                .field(profile.getField())
                .college(profile.getCollege())
                .degree(profile.getDegree())
                .linkedin(profile.getLinkedin())
                .careerStory(profile.getCareerStory())
                .whyMentor(profile.getWhyMentor())
                .bio(profile.getBio())
                .imageUrl(profile.getImageUrl())
                .verified(profile.getVerified())
                .status(profile.getStatus())
                .rating(profile.getRating())
                .sessionsCompleted(profile.getSessionsCompleted())
                .specialties(specialties.stream().map(MentorSpecialty::getSpecialty).toList())
                .skills(skills.stream().map(MentorSkill::getSkill).toList())
                .industries(industries.stream().map(MentorIndustry::getIndustry).toList())
                .timeline(timeline.stream()
                        .map(item -> MentorDetailResponse.TimelineItem.builder()
                                .year(item.getYear())
                                .title(item.getTitle())
                                .org(item.getOrg())
                                .type(item.getType())
                                .build())
                        .toList())
                .availability(availability.stream()
                        .map(slot -> MentorDetailResponse.AvailabilityItem.builder()
                                .day(slot.getDayOfWeek())
                                .slots(slot.getSlotCount())
                                .build())
                        .toList())
                .build();
    }

    public static boolean isProfileComplete(MentorProfile profile) {
        return profile.getJobTitle() != null && !profile.getJobTitle().isBlank()
                && profile.getCompany() != null && !profile.getCompany().isBlank()
                && profile.getExperienceYears() != null;
    }
}
