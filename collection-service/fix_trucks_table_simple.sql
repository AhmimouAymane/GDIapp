-- Simple fix: Drop and recreate trucks table
-- WARNING: This will delete all existing truck data!
-- Run: mysql -u root -p waste_collection_db < fix_trucks_table_simple.sql

USE waste_collection_db;

-- Drop the table (this will also drop foreign key constraints)
DROP TABLE IF EXISTS trucks;

-- The table will be recreated automatically by Hibernate on next application start
-- Or you can run the V1 migration again if Flyway is enabled

