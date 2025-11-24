-- Complete fix for trucks table
-- This script handles foreign key constraints properly
-- Run: mysql -u root -p waste_collection_db < fix_trucks_table_complete.sql

USE waste_collection_db;

-- Step 1: Drop foreign key constraints that reference trucks table
ALTER TABLE collection_routes DROP FOREIGN KEY IF EXISTS fk_route_truck;
ALTER TABLE schedules DROP FOREIGN KEY IF EXISTS fk_schedule_truck;

-- Step 2: Drop the trucks table
DROP TABLE IF EXISTS trucks;

-- Step 3: Recreate the trucks table with correct schema
CREATE TABLE trucks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    immatriculation VARCHAR(50) NOT NULL UNIQUE,
    marque VARCHAR(100) NOT NULL,
    modele VARCHAR(100) NOT NULL,
    capacite_maximale INTEGER NOT NULL,
    date_achat DATE NOT NULL,
    date_dernier_entretien DATE NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE'
);

-- Step 4: Recreate indexes
CREATE INDEX idx_trucks_immatriculation ON trucks(immatriculation);
CREATE INDEX idx_trucks_status ON trucks(status);

-- Step 5: Recreate foreign key constraints
ALTER TABLE collection_routes 
    ADD CONSTRAINT fk_route_truck 
    FOREIGN KEY (truck_id) REFERENCES trucks(id) ON DELETE RESTRICT;

ALTER TABLE schedules 
    ADD CONSTRAINT fk_schedule_truck 
    FOREIGN KEY (truck_id) REFERENCES trucks(id) ON DELETE RESTRICT;

-- Verify
DESCRIBE trucks;

