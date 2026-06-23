-- Seed users matching frontend mock accounts (Login.tsx)
-- Passwords: student123, mentor123, admin123 (BCrypt strength 12)

INSERT INTO users (id, email, password_hash, name, role, created_at) VALUES
    ('11111111-1111-1111-1111-111111111101', 'student@mentorbridge.com', '$2b$12$BdbFEigr1fwHTJsEUDHHcOg0Dgny81VvnMjd2HNag1x9EICvGpiSy', 'Arjun', 'STUDENT', CURRENT_TIMESTAMP),
    ('11111111-1111-1111-1111-111111111102', 'mentor@mentorbridge.com', '$2b$12$58dv4P7Gtfq242aM5qwK2.0lgn5rw7CtsQWcKtvqdSfKHqW89R7.S', 'Vikram', 'MENTOR', CURRENT_TIMESTAMP),
    ('11111111-1111-1111-1111-111111111103', 'admin@mentorbridge.com', '$2b$12$f8o1f.jzYSXpz6rls0Ad.uy4.HZVv375e8UiRQpSxoQt7gFi8KFMO', 'Admin', 'ADMIN', CURRENT_TIMESTAMP);

INSERT INTO student_profiles (user_id, education_level) VALUES
    ('11111111-1111-1111-1111-111111111101', 'TWELFTH');

INSERT INTO mentor_profiles (user_id, status, verified) VALUES
    ('11111111-1111-1111-1111-111111111102', 'APPROVED', TRUE);
