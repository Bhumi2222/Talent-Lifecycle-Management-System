-- Migration script to add new fields to applicant_profiles table
-- Run this if you have an existing database

ALTER TABLE applicant_profiles 
ADD COLUMN IF NOT EXISTS applicant_type VARCHAR(50) CHECK (applicant_type IN ('STUDENT', 'PROFESSIONAL')),
ADD COLUMN IF NOT EXISTS university VARCHAR(255),
ADD COLUMN IF NOT EXISTS major VARCHAR(255),
ADD COLUMN IF NOT EXISTS graduation_year INTEGER,
ADD COLUMN IF NOT EXISTS current_year VARCHAR(50) CHECK (current_year IN ('FRESHMAN', 'SOPHOMORE', 'JUNIOR', 'SENIOR', 'GRADUATE')),
ADD COLUMN IF NOT EXISTS company VARCHAR(255),
ADD COLUMN IF NOT EXISTS job_title VARCHAR(255);

