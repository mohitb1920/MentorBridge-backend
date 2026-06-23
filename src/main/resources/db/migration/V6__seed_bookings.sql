-- Additional students for mentor booking request seeds
INSERT INTO users (id, email, password_hash, name, role, created_at) VALUES
    ('33333333-3333-3333-3333-333333333301', 'rohan@mentorbridge.com', '$2b$12$BdbFEigr1fwHTJsEUDHHcOg0Dgny81VvnMjd2HNag1x9EICvGpiSy', 'Rohan Das', 'STUDENT', CURRENT_TIMESTAMP),
    ('33333333-3333-3333-3333-333333333302', 'sneha.i@mentorbridge.com', '$2b$12$BdbFEigr1fwHTJsEUDHHcOg0Dgny81VvnMjd2HNag1x9EICvGpiSy', 'Sneha Iyer', 'STUDENT', CURRENT_TIMESTAMP),
    ('33333333-3333-3333-3333-333333333303', 'karan@mentorbridge.com', '$2b$12$BdbFEigr1fwHTJsEUDHHcOg0Dgny81VvnMjd2HNag1x9EICvGpiSy', 'Karan Singh', 'STUDENT', CURRENT_TIMESTAMP);

INSERT INTO student_profiles (user_id, education_level) VALUES
    ('33333333-3333-3333-3333-333333333301', 'COLLEGE'),
    ('33333333-3333-3333-3333-333333333302', 'TWELFTH'),
    ('33333333-3333-3333-3333-333333333303', 'COLLEGE');

-- Arjun's bookings (MyBookings.tsx)
INSERT INTO bookings (id, student_id, mentor_id, topic, description, scheduled_at, duration_minutes, status) VALUES
    ('44444444-4444-4444-4444-444444444401', '11111111-1111-1111-1111-111111111101', '22222222-2222-2222-2222-222222222201', 'Career guidance for software engineering', 'Exploring software engineering career paths and skills to focus on.', '2026-06-25 14:00:00', 30, 'PENDING'),
    ('44444444-4444-4444-4444-444444444402', '11111111-1111-1111-1111-111111111101', '22222222-2222-2222-2222-222222222203', 'MBA entrance preparation strategy', 'Need guidance on CAT prep and profile building for IIMs.', '2026-06-27 11:00:00', 30, 'ACCEPTED'),
    ('44444444-4444-4444-4444-444444444403', '11111111-1111-1111-1111-111111111101', '11111111-1111-1111-1111-111111111102', 'Product management career roadmap', 'Want to understand how to transition into product management.', '2026-06-28 15:00:00', 30, 'ACCEPTED'),
    ('44444444-4444-4444-4444-444444444404', '11111111-1111-1111-1111-111111111101', '22222222-2222-2222-2222-222222222202', 'NEET preparation tips and strategy', 'Looking for NEET prep strategy and study plan.', '2026-06-16 10:00:00', 30, 'COMPLETED'),
    ('44444444-4444-4444-4444-444444444405', '11111111-1111-1111-1111-111111111101', '22222222-2222-2222-2222-222222222204', 'AI/ML career path discussion', 'Interested in data science and AI career opportunities.', '2026-06-14 09:00:00', 30, 'COMPLETED'),
    ('44444444-4444-4444-4444-444444444406', '11111111-1111-1111-1111-111111111101', '22222222-2222-2222-2222-222222222201', 'System design interview prep', 'Preparing for system design interviews at top tech companies.', '2026-06-24 16:00:00', 30, 'REJECTED');

-- Pending requests for Vikram (mentor dashboard)
INSERT INTO bookings (id, student_id, mentor_id, topic, description, scheduled_at, duration_minutes, status) VALUES
    ('44444444-4444-4444-4444-444444444407', '33333333-3333-3333-3333-333333333301', '11111111-1111-1111-1111-111111111102', 'Career switch to Product Management', 'Want to understand how to transition from engineering to PM roles at top tech companies.', '2026-06-26 17:00:00', 45, 'PENDING'),
    ('44444444-4444-4444-4444-444444444408', '33333333-3333-3333-3333-333333333302', '11111111-1111-1111-1111-111111111102', 'College admission strategy for IIMs', 'Looking for advice on profile building and application strategy for IIM admissions.', '2026-06-29 16:00:00', 45, 'PENDING'),
    ('44444444-4444-4444-4444-444444444409', '33333333-3333-3333-3333-333333333303', '11111111-1111-1111-1111-111111111102', 'Internship guidance — Finance sector', 'Want to explore investment banking internships and recruitment process.', '2026-06-30 14:00:00', 45, 'PENDING');
