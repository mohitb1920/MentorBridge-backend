package com.mentorbridge.mentor.mentor;

import com.mentorbridge.mentor.common.PageResponse;
import com.mentorbridge.mentor.mentor.dto.MentorDetailResponse;
import com.mentorbridge.mentor.mentor.dto.MentorListItemResponse;
import com.mentorbridge.mentor.mentor.dto.MentorProfileRequest;
import com.mentorbridge.mentor.mentor.dto.MentorProfileResponse;
import com.mentorbridge.mentor.security.UserPrincipal;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/mentors")
@RequiredArgsConstructor
public class MentorController {

    private final MentorService mentorService;

    @GetMapping
    public ResponseEntity<PageResponse<MentorListItemResponse>> listMentors(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String field,
            @RequestParam(required = false) String company,
            @RequestParam(required = false) Integer minExp,
            @RequestParam(required = false) Integer maxExp,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        return ResponseEntity.ok(mentorService.listMentors(search, field, company, minExp, maxExp, page, size));
    }

    @GetMapping("/featured")
    public ResponseEntity<List<MentorListItemResponse>> getFeatured() {
        return ResponseEntity.ok(mentorService.getFeatured());
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('MENTOR')")
    public ResponseEntity<MentorProfileResponse> getMyProfile(@AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(mentorService.getMyProfile(principal.getId()));
    }

    @PostMapping("/profile")
    @PreAuthorize("hasRole('MENTOR')")
    public ResponseEntity<MentorProfileResponse> submitProfile(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody MentorProfileRequest request) {
        return ResponseEntity.ok(mentorService.submitProfile(principal.getId(), request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MentorDetailResponse> getMentorById(@PathVariable UUID id) {
        return ResponseEntity.ok(mentorService.getMentorById(id));
    }
}
