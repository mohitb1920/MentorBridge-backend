CREATE TABLE saved_mentors (
    student_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    mentor_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (student_id, mentor_id)
);

CREATE INDEX idx_saved_mentors_student_id ON saved_mentors(student_id);
