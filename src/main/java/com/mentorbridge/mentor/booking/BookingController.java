package com.mentorbridge.mentor.booking;

import com.mentorbridge.mentor.booking.dto.BookingResponse;
import com.mentorbridge.mentor.booking.dto.CreateBookingRequest;
import com.mentorbridge.mentor.booking.dto.MentorBookingStatsResponse;
import com.mentorbridge.mentor.security.UserPrincipal;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<BookingResponse> createBooking(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody CreateBookingRequest request) {
        BookingResponse response = bookingService.createBooking(principal.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<BookingResponse>> getMyBookings(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = false) BookingStatus status) {
        return ResponseEntity.ok(bookingService.getStudentBookings(principal.getId(), status));
    }

    @GetMapping("/requests")
    @PreAuthorize("hasRole('MENTOR')")
    public ResponseEntity<List<BookingResponse>> getMentorRequests(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = false) BookingStatus status) {
        return ResponseEntity.ok(bookingService.getMentorRequests(principal.getId(), status));
    }

    @PatchMapping("/{id}/accept")
    @PreAuthorize("hasRole('MENTOR')")
    public ResponseEntity<BookingResponse> acceptBooking(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable UUID id) {
        return ResponseEntity.ok(bookingService.acceptBooking(principal.getId(), id));
    }

    @PatchMapping("/{id}/reject")
    @PreAuthorize("hasRole('MENTOR')")
    public ResponseEntity<BookingResponse> rejectBooking(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable UUID id) {
        return ResponseEntity.ok(bookingService.rejectBooking(principal.getId(), id));
    }

    @GetMapping("/mentor/stats")
    @PreAuthorize("hasRole('MENTOR')")
    public ResponseEntity<MentorBookingStatsResponse> getMentorStats(
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(bookingService.getMentorStats(principal.getId()));
    }
}
