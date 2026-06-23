package com.mentorbridge.mentor.student;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SavedMentorId implements Serializable {
    private UUID studentId;
    private UUID mentorId;
}
