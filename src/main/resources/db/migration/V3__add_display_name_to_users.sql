-- Add display_name column to users table to sync with user profile displayName
ALTER TABLE users
  ADD COLUMN IF NOT EXISTS display_name VARCHAR(150) NULL;

