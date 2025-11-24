-- Run this SQL in IntelliJ Database Console to fix Flyway failed migration
-- Connect to waste_collection_db database first

-- Option 1: Delete the failed migration record
DELETE FROM flyway_schema_history WHERE version = '1' AND success = 0;

-- Option 2: If Option 1 doesn't work, drop the entire flyway history table
-- DROP TABLE IF EXISTS flyway_schema_history;

-- Option 3: Drop and recreate the entire database (nuclear option)
-- DROP DATABASE IF EXISTS waste_collection_db;
-- CREATE DATABASE waste_collection_db;

