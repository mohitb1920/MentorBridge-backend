CREATE TYPE user_role AS ENUM ('STUDENT', 'MENTOR', 'ADMIN');
CREATE TYPE mentor_status AS ENUM ('PENDING', 'APPROVED', 'REJECTED');
CREATE TYPE education_level AS ENUM ('ELEVENTH', 'TWELFTH', 'COLLEGE');

CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    role user_role NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE student_profiles (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    education_level education_level,
    phone_number VARCHAR(50)
);

CREATE TABLE mentor_profiles (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    status mentor_status NOT NULL DEFAULT 'PENDING',
    verified BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_role ON users(role);
