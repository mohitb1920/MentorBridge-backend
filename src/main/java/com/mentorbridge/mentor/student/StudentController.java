package com.mentorbridge.mentor.student;

import com.mentorbridge.mentor.mentor.dto.MentorListItemResponse;
import com.mentorbridge.mentor.security.UserPrincipal;
import com.mentorbridge.mentor.student.dto.StudentProfileResponse;
import com.mentorbridge.mentor.student.dto.UpdateStudentProfileRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<StudentProfileResponse> getMyProfile(@AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(studentService.getMyProfile(principal.getId()));
    }

    @PutMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<StudentProfileResponse> updateMyProfile(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody UpdateStudentProfileRequest request) {
        return ResponseEntity.ok(studentService.updateMyProfile(principal.getId(), request));
    }

    @GetMapping("/saved-mentors")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<MentorListItemResponse>> getSavedMentors(@AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(studentService.getSavedMentors(principal.getId()));
    }

    @GetMapping("/saved-mentors/{mentorId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Map<String, Boolean>> isMentorSaved(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable UUID mentorId) {
        return ResponseEntity.ok(Map.of(
                "saved", studentService.isMentorSaved(principal.getId(), mentorId)));
    }

    @PostMapping("/saved-mentors/{mentorId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Void> saveMentor(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable UUID mentorId) {
        studentService.saveMentor(principal.getId(), mentorId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/saved-mentors/{mentorId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Void> unsaveMentor(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable UUID mentorId) {
        studentService.unsaveMentor(principal.getId(), mentorId);
        return ResponseEntity.noContent().build();
    }
}
