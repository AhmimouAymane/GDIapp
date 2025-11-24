-- Run this SQL in IntelliJ Database Console to fix Flyway checksum mismatch
-- Connect to waste_collection_db database first

-- Option 1: Delete the migration record (recommended)
DELETE FROM flyway_schema_history WHERE version = '1';

-- Option 2: If Option 1 doesn't work, drop all tables and flyway history
-- DROP TABLE IF EXISTS flyway_schema_history;
-- DROP TABLE IF EXISTS schedules;
-- DROP TABLE IF EXISTS collection_routes;
-- DROP TABLE IF EXISTS trucks;
-- DROP TABLE IF EXISTS drivers;

-- Option 3: Drop and recreate the entire database (nuclear option)
-- DROP DATABASE IF EXISTS waste_collection_db;
-- CREATE DATABASE waste_collection_db;

