-- Interview Database Schema
-- PostgreSQL Database
-- Uses UUID for all primary keys and foreign keys

-- Enable UUID extension
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL CHECK (role IN ('ADMIN', 'OFFICIAL', 'APPLICANT')),
    is_active BOOLEAN NOT NULL DEFAULT true,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT false,
    deleted_at TIMESTAMP,
    deleted_by UUID
);

CREATE INDEX IF NOT EXISTS idx_user_email ON users(email);
CREATE INDEX IF NOT EXISTS idx_users_is_deleted ON users(is_deleted);

-- Applicant Profiles Table
CREATE TABLE IF NOT EXISTS applicant_profiles (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL UNIQUE,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    address VARCHAR(500),
    city VARCHAR(100),
    state VARCHAR(100),
    country VARCHAR(100),
    zip_code VARCHAR(20),
    linkedin_url VARCHAR(255),
    portfolio_url VARCHAR(255),
    applicant_type VARCHAR(50) CHECK (applicant_type IN ('STUDENT', 'PROFESSIONAL')),
    university VARCHAR(255),
    major VARCHAR(255),
    graduation_year INTEGER,
    current_year VARCHAR(50) CHECK (current_year IN ('FRESHMAN', 'SOPHOMORE', 'JUNIOR', 'SENIOR', 'GRADUATE')),
    company VARCHAR(255),
    job_title VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT false,
    deleted_at TIMESTAMP,
    deleted_by UUID
);

CREATE INDEX IF NOT EXISTS idx_applicant_user_id ON applicant_profiles(user_id);
CREATE INDEX IF NOT EXISTS idx_applicant_profiles_is_deleted ON applicant_profiles(is_deleted);

-- Resumes Table
CREATE TABLE IF NOT EXISTS resumes (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL,
    applicant_profile_id UUID NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    original_file_name VARCHAR(255) NOT NULL,
    file_path VARCHAR(500) NOT NULL,
    file_size BIGINT NOT NULL,
    mime_type VARCHAR(100) NOT NULL,
    file_hash VARCHAR(64),
    is_parsed BOOLEAN NOT NULL DEFAULT false,
    parsing_status VARCHAR(50),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT false,
    deleted_at TIMESTAMP,
    deleted_by UUID
);

CREATE INDEX IF NOT EXISTS idx_resume_user_id ON resumes(user_id);
CREATE INDEX IF NOT EXISTS idx_resume_applicant_profile_id ON resumes(applicant_profile_id);
CREATE INDEX IF NOT EXISTS idx_resumes_is_deleted ON resumes(is_deleted);

-- Resume Parsed Data Table
CREATE TABLE IF NOT EXISTS resume_parsed_data (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    resume_id UUID NOT NULL UNIQUE,
    parsed_name VARCHAR(200),
    parsed_email VARCHAR(255),
    parsed_phone VARCHAR(20),
    skills TEXT,
    education TEXT,
    experience TEXT,
    summary TEXT,
    raw_parsed_data TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT false,
    deleted_at TIMESTAMP,
    deleted_by UUID
);

CREATE INDEX IF NOT EXISTS idx_parsed_resume_id ON resume_parsed_data(resume_id);
CREATE INDEX IF NOT EXISTS idx_resume_parsed_data_is_deleted ON resume_parsed_data(is_deleted);

-- Candidate Lifecycle Table
CREATE TABLE IF NOT EXISTS candidate_lifecycle (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL,
    applicant_profile_id UUID NOT NULL,
    stage VARCHAR(50) NOT NULL CHECK (stage IN ('REGISTERED', 'SCREENING', 'INTERVIEW', 'OFFER', 'HIRED', 'REJECTED', 'ON_HOLD')),
    notes TEXT,
    assigned_to VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT false,
    deleted_at TIMESTAMP,
    deleted_by UUID
);

CREATE INDEX IF NOT EXISTS idx_lifecycle_user_id ON candidate_lifecycle(user_id);
CREATE INDEX IF NOT EXISTS idx_lifecycle_applicant_profile_id ON candidate_lifecycle(applicant_profile_id);
CREATE INDEX IF NOT EXISTS idx_lifecycle_stage ON candidate_lifecycle(stage);
CREATE INDEX IF NOT EXISTS idx_candidate_lifecycle_is_deleted ON candidate_lifecycle(is_deleted);

-- Function to update updated_at timestamp
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ language 'plpgsql';

-- Triggers to automatically update updated_at
CREATE TRIGGER update_users_updated_at BEFORE UPDATE ON users
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_applicant_profiles_updated_at BEFORE UPDATE ON applicant_profiles
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_resumes_updated_at BEFORE UPDATE ON resumes
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_resume_parsed_data_updated_at BEFORE UPDATE ON resume_parsed_data
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_candidate_lifecycle_updated_at BEFORE UPDATE ON candidate_lifecycle
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
