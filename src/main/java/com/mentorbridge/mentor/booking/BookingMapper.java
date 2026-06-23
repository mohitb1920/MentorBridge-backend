package com.mentorbridge.mentor.booking;

import com.mentorbridge.mentor.booking.dto.BookingResponse;
import com.mentorbridge.mentor.user.MentorProfile;
import com.mentorbridge.mentor.user.MentorProfileRepository;

import java.util.UUID;

public final class BookingMapper {

    private BookingMapper() {
    }

    public static BookingResponse toResponse(Booking booking, MentorProfileRepository mentorProfileRepository) {
        MentorProfile mentorProfile = mentorProfileRepository.findById(booking.getMentor().getId()).orElse(null);

        return BookingResponse.builder()
                .id(booking.getId())
                .studentId(booking.getStudent().getId())
                .studentName(booking.getStudent().getName())
                .mentorId(booking.getMentor().getId())
                .mentorName(booking.getMentor().getName())
                .mentorJobTitle(mentorProfile != null ? mentorProfile.getJobTitle() : null)
                .mentorCompany(mentorProfile != null ? mentorProfile.getCompany() : null)
                .mentorImageUrl(mentorProfile != null ? mentorProfile.getImageUrl() : null)
                .topic(booking.getTopic())
                .description(booking.getDescription())
                .scheduledAt(booking.getScheduledAt())
                .durationMinutes(booking.getDurationMinutes())
                .status(booking.getStatus())
                .createdAt(booking.getCreatedAt())
                .build();
    }
}
