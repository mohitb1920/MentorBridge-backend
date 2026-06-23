package com.mentorbridge.mentor.booking;

import com.mentorbridge.mentor.booking.dto.BookingResponse;
import com.mentorbridge.mentor.booking.dto.CreateBookingRequest;
import com.mentorbridge.mentor.booking.dto.MentorBookingStatsResponse;
import com.mentorbridge.mentor.exception.ResourceNotFoundException;
import com.mentorbridge.mentor.notification.NotificationService;
import com.mentorbridge.mentor.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final MentorProfileRepository mentorProfileRepository;
    private final NotificationService notificationService;

    @Transactional
    public BookingResponse createBooking(UUID studentId, CreateBookingRequest request) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        if (student.getRole() != Role.STUDENT) {
            throw new AccessDeniedException("Only students can create bookings");
        }

        User mentor = userRepository.findById(request.getMentorId())
                .orElseThrow(() -> new ResourceNotFoundException("Mentor not found"));

        MentorProfile mentorProfile = mentorProfileRepository.findById(mentor.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Mentor not found"));

        if (mentorProfile.getStatus() != MentorStatus.APPROVED) {
            throw new IllegalArgumentException("Mentor is not available for bookings");
        }

        if (mentor.getId().equals(studentId)) {
            throw new IllegalArgumentException("Cannot book a session with yourself");
        }

        Booking booking = Booking.builder()
                .student(student)
                .mentor(mentor)
                .topic(request.getTopic().trim())
                .description(request.getDescription())
                .scheduledAt(request.getScheduledAt())
                .durationMinutes(request.getDurationMinutes() != null ? request.getDurationMinutes() : 30)
                .status(BookingStatus.PENDING)
                .build();

        Booking saved = bookingRepository.save(booking);
        notificationService.notifyBookingCreated(saved);
        return BookingMapper.toResponse(saved, mentorProfileRepository);
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> getStudentBookings(UUID studentId, BookingStatus status) {
        List<Booking> bookings = status != null
                ? bookingRepository.findByStudentIdAndStatusOrderByScheduledAtDesc(studentId, status)
                : bookingRepository.findByStudentIdOrderByScheduledAtDesc(studentId);

        return bookings.stream()
                .map(booking -> BookingMapper.toResponse(booking, mentorProfileRepository))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> getMentorRequests(UUID mentorId, BookingStatus status) {
        List<Booking> bookings = status != null
                ? bookingRepository.findByMentorIdAndStatusOrderByScheduledAtDesc(mentorId, status)
                : bookingRepository.findByMentorIdOrderByScheduledAtDesc(mentorId);

        return bookings.stream()
                .map(booking -> BookingMapper.toResponse(booking, mentorProfileRepository))
                .toList();
    }

    @Transactional
    public BookingResponse acceptBooking(UUID mentorId, UUID bookingId) {
        Booking booking = findMentorBooking(mentorId, bookingId);

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new IllegalArgumentException("Only pending bookings can be accepted");
        }

        booking.setStatus(BookingStatus.ACCEPTED);
        Booking saved = bookingRepository.save(booking);
        notificationService.notifyBookingAccepted(saved);
        return BookingMapper.toResponse(saved, mentorProfileRepository);
    }

    @Transactional
    public BookingResponse rejectBooking(UUID mentorId, UUID bookingId) {
        Booking booking = findMentorBooking(mentorId, bookingId);

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new IllegalArgumentException("Only pending bookings can be rejected");
        }

        booking.setStatus(BookingStatus.REJECTED);
        Booking saved = bookingRepository.save(booking);
        notificationService.notifyBookingRejected(saved);
        return BookingMapper.toResponse(saved, mentorProfileRepository);
    }

    @Transactional(readOnly = true)
    public MentorBookingStatsResponse getMentorStats(UUID mentorId) {
        return MentorBookingStatsResponse.builder()
                .sessionsCompleted(bookingRepository.countByMentorIdAndStatus(mentorId, BookingStatus.COMPLETED))
                .pendingRequests(bookingRepository.countByMentorIdAndStatus(mentorId, BookingStatus.PENDING))
                .studentsMentored(bookingRepository.countDistinctStudentsMentored(mentorId))
                .build();
    }

    private Booking findMentorBooking(UUID mentorId, UUID bookingId) {
        return bookingRepository.findByIdAndMentorId(bookingId, mentorId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
    }
}
