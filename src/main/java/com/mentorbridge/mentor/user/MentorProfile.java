package com.mentorbridge.mentor.user;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "mentor_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MentorProfile {

    @Id
    @Column(name = "user_id")
    private UUID userId;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(nullable = false, columnDefinition = "mentor_status")
    @Builder.Default
    private MentorStatus status = MentorStatus.PENDING;

    @Column(nullable = false)
    @Builder.Default
    private Boolean verified = false;

    @Column(name = "job_title")
    private String jobTitle;

    private String company;

    @Column(name = "experience_years")
    private Integer experienceYears;

    private String field;

    private String college;

    private String degree;

    private String linkedin;

    @Column(name = "career_story")
    private String careerStory;

    @Column(name = "why_mentor")
    private String whyMentor;

    private String bio;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(nullable = false)
    @Builder.Default
    private BigDecimal rating = BigDecimal.ZERO;

    @Column(name = "sessions_completed", nullable = false)
    @Builder.Default
    private Integer sessionsCompleted = 0;
}
