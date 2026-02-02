-- Migration: Add Soft Delete Columns
-- Run this migration to add soft delete support to all tables

-- Users table
ALTER TABLE users 
ADD COLUMN IF NOT EXISTS is_deleted BOOLEAN NOT NULL DEFAULT false,
ADD COLUMN IF NOT EXISTS deleted_at TIMESTAMP,
ADD COLUMN IF NOT EXISTS deleted_by BIGINT;

-- Applicant Profiles table
ALTER TABLE applicant_profiles 
ADD COLUMN IF NOT EXISTS is_deleted BOOLEAN NOT NULL DEFAULT false,
ADD COLUMN IF NOT EXISTS deleted_at TIMESTAMP,
ADD COLUMN IF NOT EXISTS deleted_by BIGINT;

-- Resumes table
ALTER TABLE resumes 
ADD COLUMN IF NOT EXISTS is_deleted BOOLEAN NOT NULL DEFAULT false,
ADD COLUMN IF NOT EXISTS deleted_at TIMESTAMP,
ADD COLUMN IF NOT EXISTS deleted_by BIGINT;

-- Resume Parsed Data table
ALTER TABLE resume_parsed_data 
ADD COLUMN IF NOT EXISTS is_deleted BOOLEAN NOT NULL DEFAULT false,
ADD COLUMN IF NOT EXISTS deleted_at TIMESTAMP,
ADD COLUMN IF NOT EXISTS deleted_by BIGINT;

-- Candidate Lifecycle table
ALTER TABLE candidate_lifecycle 
ADD COLUMN IF NOT EXISTS is_deleted BOOLEAN NOT NULL DEFAULT false,
ADD COLUMN IF NOT EXISTS deleted_at TIMESTAMP,
ADD COLUMN IF NOT EXISTS deleted_by BIGINT;

-- Create indexes for soft delete queries
CREATE INDEX IF NOT EXISTS idx_users_is_deleted ON users(is_deleted);
CREATE INDEX IF NOT EXISTS idx_applicant_profiles_is_deleted ON applicant_profiles(is_deleted);
CREATE INDEX IF NOT EXISTS idx_resumes_is_deleted ON resumes(is_deleted);
CREATE INDEX IF NOT EXISTS idx_resume_parsed_data_is_deleted ON resume_parsed_data(is_deleted);
CREATE INDEX IF NOT EXISTS idx_candidate_lifecycle_is_deleted ON candidate_lifecycle(is_deleted);

