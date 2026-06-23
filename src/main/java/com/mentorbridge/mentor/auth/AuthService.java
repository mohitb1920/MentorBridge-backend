package com.mentorbridge.mentor.auth;

import com.mentorbridge.mentor.auth.dto.AuthResponse;
import com.mentorbridge.mentor.auth.dto.LoginRequest;
import com.mentorbridge.mentor.auth.dto.RefreshTokenRequest;
import com.mentorbridge.mentor.auth.dto.RegisterRequest;
import com.mentorbridge.mentor.auth.dto.UserSummary;
import io.jsonwebtoken.Claims;
import com.mentorbridge.mentor.security.JwtService;
import com.mentorbridge.mentor.security.UserPrincipal;
import com.mentorbridge.mentor.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final MentorProfileRepository mentorProfileRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (request.getRole() == Role.ADMIN) {
            throw new IllegalArgumentException("Admin registration is not allowed");
        }

        if (userRepository.existsByEmail(request.getEmail().toLowerCase().trim())) {
            throw new IllegalArgumentException("Email already registered");
        }

        User user = User.builder()
                .name(request.getName().trim())
                .email(request.getEmail().toLowerCase().trim())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        User savedUser = userRepository.save(user);

        if (request.getRole() == Role.STUDENT) {
            StudentProfile profile = StudentProfile.builder()
                    .user(savedUser)
                    .educationLevel(request.getEducationLevel())
                    .phoneNumber(request.getPhoneNumber())
                    .build();
            studentProfileRepository.save(profile);
        } else if (request.getRole() == Role.MENTOR) {
            MentorProfile profile = MentorProfile.builder()
                    .user(savedUser)
                    .status(MentorStatus.PENDING)
                    .verified(false)
                    .build();
            mentorProfileRepository.save(profile);
        }

        return buildAuthResponse(savedUser);
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail().toLowerCase().trim())
                .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid credentials");
        }

        return buildAuthResponse(user);
    }

    @Transactional(readOnly = true)
    public UserSummary getCurrentUser(UserPrincipal principal) {
        User user = userRepository.findById(principal.getId())
                .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));
        return buildUserSummary(user);
    }

    private AuthResponse buildAuthResponse(User user) {
        String token = jwtService.generateAccessToken(user.getId(), user.getEmail(), user.getRole().name());
        String refreshToken = jwtService.generateRefreshToken(user.getId(), user.getEmail(), user.getRole().name());
        return AuthResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .user(buildUserSummary(user))
                .build();
    }

    @Transactional(readOnly = true)
    public AuthResponse refresh(RefreshTokenRequest request) {
        Claims claims = jwtService.parseToken(request.getRefreshToken());
        if (!jwtService.isRefreshToken(claims)) {
            throw new BadCredentialsException("Invalid refresh token");
        }

        UUID userId = UUID.fromString(claims.getSubject());
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BadCredentialsException("Invalid refresh token"));

        return buildAuthResponse(user);
    }

    private UserSummary buildUserSummary(User user) {
        UserSummary.UserSummaryBuilder builder = UserSummary.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .mentorProfileCreated(false)
                .mentorStatus(null);

        if (user.getRole() == Role.MENTOR) {
            mentorProfileRepository.findById(user.getId()).ifPresent(profile -> {
                builder.mentorProfileCreated(true);
                builder.mentorStatus(profile.getStatus().name().toLowerCase());
            });
        }

        return builder.build();
    }
}
