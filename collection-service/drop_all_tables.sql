-- Run this SQL in IntelliJ Database Console to drop all tables
-- Connect to waste_collection_db database first

-- Drop all tables in correct order (respecting foreign keys)
DROP TABLE IF EXISTS schedules;
DROP TABLE IF EXISTS collection_routes;
DROP TABLE IF EXISTS trucks;
DROP TABLE IF EXISTS drivers;

-- Drop Flyway history table
DROP TABLE IF EXISTS flyway_schema_history;

