-- Seed mentor users and profiles from ExploreMentors.tsx mock data
-- Password for new mentors: mentor123

INSERT INTO users (id, email, password_hash, name, role, created_at) VALUES
    ('22222222-2222-2222-2222-222222222201', 'priya@mentorbridge.com', '$2b$12$58dv4P7Gtfq242aM5qwK2.0lgn5rw7CtsQWcKtvqdSfKHqW89R7.S', 'Priya Sharma', 'MENTOR', CURRENT_TIMESTAMP),
    ('22222222-2222-2222-2222-222222222202', 'rajesh@mentorbridge.com', '$2b$12$58dv4P7Gtfq242aM5qwK2.0lgn5rw7CtsQWcKtvqdSfKHqW89R7.S', 'Rajesh Kumar', 'MENTOR', CURRENT_TIMESTAMP),
    ('22222222-2222-2222-2222-222222222203', 'ananya@mentorbridge.com', '$2b$12$58dv4P7Gtfq242aM5qwK2.0lgn5rw7CtsQWcKtvqdSfKHqW89R7.S', 'Ananya Patel', 'MENTOR', CURRENT_TIMESTAMP),
    ('22222222-2222-2222-2222-222222222204', 'sneha@mentorbridge.com', '$2b$12$58dv4P7Gtfq242aM5qwK2.0lgn5rw7CtsQWcKtvqdSfKHqW89R7.S', 'Sneha Reddy', 'MENTOR', CURRENT_TIMESTAMP),
    ('22222222-2222-2222-2222-222222222205', 'arjun.m@mentorbridge.com', '$2b$12$58dv4P7Gtfq242aM5qwK2.0lgn5rw7CtsQWcKtvqdSfKHqW89R7.S', 'Arjun Mehta', 'MENTOR', CURRENT_TIMESTAMP);

-- Vikram (existing login account) — Product Manager at Microsoft
UPDATE mentor_profiles SET
    job_title = 'Product Manager',
    company = 'Microsoft',
    experience_years = 12,
    field = 'Management & MBA',
    college = 'BITS Pilani',
    degree = 'B.E. in Computer Science',
    bio = 'Experienced product leader helping students break into product management and strategy roles.',
    image_url = 'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=200&h=200&fit=crop&crop=face',
    rating = 4.7,
    sessions_completed = 68,
    status = 'APPROVED',
    verified = TRUE
WHERE user_id = '11111111-1111-1111-1111-111111111102';

INSERT INTO mentor_profiles (user_id, status, verified, job_title, company, experience_years, field, college, degree, bio, image_url, rating, sessions_completed) VALUES
    ('22222222-2222-2222-2222-222222222201', 'APPROVED', TRUE, 'Senior Software Engineer', 'Google', 8, 'Engineering', 'IIT Bombay', 'B.Tech in Computer Science', 'Passionate about helping students navigate the tech industry.', 'https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=200&h=200&fit=crop&crop=face', 4.9, 124),
    ('22222222-2222-2222-2222-222222222202', 'APPROVED', TRUE, 'Cardiologist', 'AIIMS Delhi', 15, 'Doctors', 'AIIMS Delhi', 'MBBS, MD Cardiology', 'Guiding aspiring doctors through NEET prep and medical careers.', 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=200&h=200&fit=crop&crop=face', 4.8, 95),
    ('22222222-2222-2222-2222-222222222203', 'APPROVED', TRUE, 'Investment Banker', 'Goldman Sachs', 10, 'Finance & Business', 'IIM Ahmedabad', 'MBA Finance', 'Helping students prepare for finance careers and MBA admissions.', 'https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=200&h=200&fit=crop&crop=face', 4.9, 110),
    ('22222222-2222-2222-2222-222222222204', 'APPROVED', TRUE, 'Data Scientist', 'Amazon', 6, 'Engineering', 'IIT Madras', 'M.Tech in Data Science', 'Mentoring students in AI/ML and data science career paths.', 'https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=200&h=200&fit=crop&crop=face', 4.8, 87),
    ('22222222-2222-2222-2222-222222222205', 'APPROVED', TRUE, 'Orthopedic Surgeon', 'Fortis Hospital', 20, 'Doctors', 'JIPMER', 'MBBS, MS Orthopedics', 'Supporting medical aspirants with NEET strategy and surgery insights.', 'https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=200&h=200&fit=crop&crop=face', 4.9, 142);

INSERT INTO mentor_specialties (mentor_id, specialty) VALUES
    ('11111111-1111-1111-1111-111111111102', 'Product Management'),
    ('11111111-1111-1111-1111-111111111102', 'Strategy'),
    ('22222222-2222-2222-2222-222222222201', 'Web Development'),
    ('22222222-2222-2222-2222-222222222201', 'System Design'),
    ('22222222-2222-2222-2222-222222222202', 'NEET Prep'),
    ('22222222-2222-2222-2222-222222222202', 'Cardiology'),
    ('22222222-2222-2222-2222-222222222203', 'Finance'),
    ('22222222-2222-2222-2222-222222222203', 'MBA Prep'),
    ('22222222-2222-2222-2222-222222222204', 'AI/ML'),
    ('22222222-2222-2222-2222-222222222204', 'Data Science'),
    ('22222222-2222-2222-2222-222222222205', 'NEET Prep'),
    ('22222222-2222-2222-2222-222222222205', 'Surgery');

INSERT INTO mentor_skills (mentor_id, skill) VALUES
    ('22222222-2222-2222-2222-222222222201', 'System Design'),
    ('22222222-2222-2222-2222-222222222201', 'React'),
    ('22222222-2222-2222-2222-222222222201', 'Node.js'),
    ('22222222-2222-2222-2222-222222222201', 'Cloud Architecture');

INSERT INTO mentor_industries (mentor_id, industry) VALUES
    ('22222222-2222-2222-2222-222222222201', 'Technology'),
    ('22222222-2222-2222-2222-222222222201', 'SaaS'),
    ('22222222-2222-2222-2222-222222222201', 'FinTech');

INSERT INTO career_timeline (mentor_id, year, title, org, type, sort_order) VALUES
    ('22222222-2222-2222-2222-222222222201', '2016', 'B.Tech, Computer Science', 'IIT Bombay', 'EDUCATION', 0),
    ('22222222-2222-2222-2222-222222222201', '2016', 'Software Engineer', 'Flipkart', 'WORK', 1),
    ('22222222-2222-2222-2222-222222222201', '2019', 'Senior Engineer', 'Microsoft', 'WORK', 2),
    ('22222222-2222-2222-2222-222222222201', '2022', 'Senior Software Engineer', 'Google', 'WORK', 3);

INSERT INTO availability_slots (mentor_id, day_of_week, slot_count) VALUES
    ('22222222-2222-2222-2222-222222222201', 'Mon', 2),
    ('22222222-2222-2222-2222-222222222201', 'Tue', 0),
    ('22222222-2222-2222-2222-222222222201', 'Wed', 3),
    ('22222222-2222-2222-2222-222222222201', 'Thu', 1),
    ('22222222-2222-2222-2222-222222222201', 'Fri', 2),
    ('22222222-2222-2222-2222-222222222201', 'Sat', 4),
    ('22222222-2222-2222-2222-222222222201', 'Sun', 0);
