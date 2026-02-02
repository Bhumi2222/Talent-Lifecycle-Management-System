-- Migration: Convert all primary keys and foreign keys to UUID
-- This migration converts the database schema from BIGINT IDs to UUID

-- Enable UUID extension if not already enabled
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Step 1: Add new UUID columns for primary keys
ALTER TABLE users ADD COLUMN IF NOT EXISTS id_new UUID DEFAULT gen_random_uuid();
ALTER TABLE applicant_profiles ADD COLUMN IF NOT EXISTS id_new UUID DEFAULT gen_random_uuid();
ALTER TABLE resumes ADD COLUMN IF NOT EXISTS id_new UUID DEFAULT gen_random_uuid();
ALTER TABLE resume_parsed_data ADD COLUMN IF NOT EXISTS id_new UUID DEFAULT gen_random_uuid();
ALTER TABLE candidate_lifecycle ADD COLUMN IF NOT EXISTS id_new UUID DEFAULT gen_random_uuid();

-- Step 2: Add new UUID columns for foreign keys
ALTER TABLE applicant_profiles ADD COLUMN IF NOT EXISTS user_id_new UUID;
ALTER TABLE resumes ADD COLUMN IF NOT EXISTS user_id_new UUID;
ALTER TABLE resumes ADD COLUMN IF NOT EXISTS applicant_profile_id_new UUID;
ALTER TABLE resume_parsed_data ADD COLUMN IF NOT EXISTS resume_id_new UUID;
ALTER TABLE candidate_lifecycle ADD COLUMN IF NOT EXISTS user_id_new UUID;
ALTER TABLE candidate_lifecycle ADD COLUMN IF NOT EXISTS applicant_profile_id_new UUID;
ALTER TABLE users ADD COLUMN IF NOT EXISTS deleted_by_new UUID;

-- Step 3: Populate new UUID columns with mappings
-- Note: This assumes you want to keep existing relationships
-- For a fresh database, you can skip this and just use the new columns

-- Step 4: Drop old foreign key constraints (if they exist)
-- PostgreSQL doesn't have named constraints in the same way, but we need to handle them
-- This is a simplified version - adjust based on your actual constraint names

-- Step 5: Drop old columns and rename new ones
-- WARNING: This will delete all existing data. Only run on a fresh database or after data migration.

-- For a fresh database, use this approach:
/*
DROP TABLE IF EXISTS candidate_lifecycle CASCADE;
DROP TABLE IF EXISTS resume_parsed_data CASCADE;
DROP TABLE IF EXISTS resumes CASCADE;
DROP TABLE IF EXISTS applicant_profiles CASCADE;
DROP TABLE IF EXISTS users CASCADE;

-- Recreate tables with UUID
CREATE TABLE users (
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

CREATE INDEX idx_user_email ON users(email);
CREATE INDEX idx_users_is_deleted ON users(is_deleted);

CREATE TABLE applicant_profiles (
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

CREATE INDEX idx_applicant_user_id ON applicant_profiles(user_id);
CREATE INDEX idx_applicant_profiles_is_deleted ON applicant_profiles(is_deleted);

CREATE TABLE resumes (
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

CREATE INDEX idx_resume_user_id ON resumes(user_id);
CREATE INDEX idx_resume_applicant_profile_id ON resumes(applicant_profile_id);
CREATE INDEX idx_resumes_is_deleted ON resumes(is_deleted);

CREATE TABLE resume_parsed_data (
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

CREATE INDEX idx_parsed_resume_id ON resume_parsed_data(resume_id);
CREATE INDEX idx_resume_parsed_data_is_deleted ON resume_parsed_data(is_deleted);

CREATE TABLE candidate_lifecycle (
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

CREATE INDEX idx_lifecycle_user_id ON candidate_lifecycle(user_id);
CREATE INDEX idx_lifecycle_applicant_profile_id ON candidate_lifecycle(applicant_profile_id);
CREATE INDEX idx_lifecycle_stage ON candidate_lifecycle(stage);
CREATE INDEX idx_candidate_lifecycle_is_deleted ON candidate_lifecycle(is_deleted);
*/

-- For existing database with data, you would need a more complex migration
-- This script is provided for reference - adjust based on your needs

