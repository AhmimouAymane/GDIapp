-- Fix trucks table: Remove license_plate column and ensure immatriculation exists
-- Run this script in your MySQL database: mysql -u root -p waste_collection_db < fix_trucks_table.sql

USE waste_collection_db;

-- Step 1: Check if license_plate column exists and drop it if it does
-- (MySQL doesn't support IF EXISTS for DROP COLUMN, so we'll handle errors)
SET @dbname = DATABASE();
SET @tablename = 'trucks';
SET @columnname = 'license_plate';
SET @preparedStatement = (SELECT IF(
  (
    SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
    WHERE
      (TABLE_SCHEMA = @dbname)
      AND (TABLE_NAME = @tablename)
      AND (COLUMN_NAME = @columnname)
  ) > 0,
  CONCAT('ALTER TABLE ', @tablename, ' DROP COLUMN ', @columnname),
  'SELECT "Column license_plate does not exist" AS message'
));
PREPARE alterIfExists FROM @preparedStatement;
EXECUTE alterIfExists;
DEALLOCATE PREPARE alterIfExists;

-- Step 2: Ensure immatriculation column exists with correct properties
-- If it doesn't exist, create it
SET @columnname2 = 'immatriculation';
SET @preparedStatement2 = (SELECT IF(
  (
    SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
    WHERE
      (TABLE_SCHEMA = @dbname)
      AND (TABLE_NAME = @tablename)
      AND (COLUMN_NAME = @columnname2)
  ) = 0,
  CONCAT('ALTER TABLE ', @tablename, ' ADD COLUMN ', @columnname2, ' VARCHAR(50) NOT NULL UNIQUE'),
  'SELECT "Column immatriculation already exists" AS message'
));
PREPARE alterIfNotExists FROM @preparedStatement2;
EXECUTE alterIfNotExists;
DEALLOCATE PREPARE alterIfNotExists;

-- Step 3: Verify the table structure
DESCRIBE trucks;

