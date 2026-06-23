CREATE TYPE timeline_type AS ENUM ('EDUCATION', 'WORK');

ALTER TABLE mentor_profiles
    ADD COLUMN job_title VARCHAR(255),
    ADD COLUMN company VARCHAR(255),
    ADD COLUMN experience_years INTEGER,
    ADD COLUMN field VARCHAR(255),
    ADD COLUMN college VARCHAR(255),
    ADD COLUMN degree VARCHAR(255),
    ADD COLUMN linkedin VARCHAR(500),
    ADD COLUMN career_story TEXT,
    ADD COLUMN why_mentor TEXT,
    ADD COLUMN bio TEXT,
    ADD COLUMN image_url VARCHAR(1000),
    ADD COLUMN rating DECIMAL(3, 2) NOT NULL DEFAULT 0,
    ADD COLUMN sessions_completed INTEGER NOT NULL DEFAULT 0;

CREATE TABLE mentor_specialties (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    mentor_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    specialty VARCHAR(255) NOT NULL
);

CREATE TABLE mentor_skills (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    mentor_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    skill VARCHAR(255) NOT NULL
);

CREATE TABLE mentor_industries (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    mentor_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    industry VARCHAR(255) NOT NULL
);

CREATE TABLE career_timeline (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    mentor_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    year VARCHAR(10) NOT NULL,
    title VARCHAR(255) NOT NULL,
    org VARCHAR(255) NOT NULL,
    type timeline_type NOT NULL,
    sort_order INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE availability_slots (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    mentor_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    day_of_week VARCHAR(10) NOT NULL,
    slot_count INTEGER NOT NULL DEFAULT 0,
    UNIQUE (mentor_id, day_of_week)
);

CREATE INDEX idx_mentor_profiles_status ON mentor_profiles(status);
CREATE INDEX idx_mentor_profiles_field ON mentor_profiles(field);
CREATE INDEX idx_mentor_profiles_company ON mentor_profiles(company);
CREATE INDEX idx_mentor_specialties_mentor_id ON mentor_specialties(mentor_id);
