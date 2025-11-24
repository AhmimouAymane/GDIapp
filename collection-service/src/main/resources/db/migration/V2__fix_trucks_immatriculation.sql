-- Fix trucks table: rename license_plate to immatriculation
-- This migration handles the case where Hibernate created the column with a different name
-- If the column doesn't exist, this will fail but Flyway will mark it as executed
-- Run this manually if needed: ALTER TABLE trucks CHANGE COLUMN license_plate immatriculation VARCHAR(50) NOT NULL UNIQUE;

-- Note: If you get an error that license_plate doesn't exist, the table is already correct
-- You can safely ignore the error or comment out this migration

