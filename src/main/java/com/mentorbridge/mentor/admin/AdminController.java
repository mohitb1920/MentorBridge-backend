package com.mentorbridge.mentor.admin;

import com.mentorbridge.mentor.admin.dto.AdminStatsResponse;
import com.mentorbridge.mentor.admin.dto.PendingMentorResponse;
import com.mentorbridge.mentor.mentor.dto.MentorProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/stats")
    public ResponseEntity<AdminStatsResponse> getStats() {
        return ResponseEntity.ok(adminService.getStats());
    }

    @GetMapping("/mentors/pending")
    public ResponseEntity<List<PendingMentorResponse>> getPendingMentors() {
        return ResponseEntity.ok(adminService.getPendingMentors());
    }

    @PatchMapping("/mentors/{id}/approve")
    public ResponseEntity<MentorProfileResponse> approveMentor(@PathVariable UUID id) {
        return ResponseEntity.ok(adminService.approveMentor(id));
    }

    @PatchMapping("/mentors/{id}/reject")
    public ResponseEntity<MentorProfileResponse> rejectMentor(@PathVariable UUID id) {
        return ResponseEntity.ok(adminService.rejectMentor(id));
    }
}
