-- Migration initiale : Création du schéma de base de données
-- Version: 1.0
-- Description: Création des tables pour le service des capteurs IoT

-- Table: locations
CREATE TABLE IF NOT EXISTS locations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    latitude DOUBLE NOT NULL,
    longitude DOUBLE NOT NULL,
    address VARCHAR(200),
    city VARCHAR(100),
    postal_code VARCHAR(10),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_latitude_longitude (latitude, longitude)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table: containers
CREATE TABLE IF NOT EXISTS containers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    container_code VARCHAR(50) NOT NULL UNIQUE,
    capacity DOUBLE NOT NULL,
    current_level DOUBLE NOT NULL DEFAULT 0,
    container_type VARCHAR(50) NOT NULL,
    location_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (location_id) REFERENCES locations(id) ON DELETE RESTRICT,
    INDEX idx_container_code (container_code),
    INDEX idx_container_type (container_type),
    INDEX idx_location_id (location_id),
    INDEX idx_current_level (current_level)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table: sensors
CREATE TABLE IF NOT EXISTS sensors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sensor_code VARCHAR(50) NOT NULL UNIQUE,
    sensor_type VARCHAR(50) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    manufacturer VARCHAR(100),
    model VARCHAR(50),
    battery_level INT,
    last_maintenance_date TIMESTAMP NULL,
    container_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (container_id) REFERENCES containers(id) ON DELETE SET NULL,
    INDEX idx_sensor_code (sensor_code),
    INDEX idx_sensor_type (sensor_type),
    INDEX idx_is_active (is_active),
    INDEX idx_container_id (container_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table: measurements
CREATE TABLE IF NOT EXISTS measurements (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sensor_id BIGINT NOT NULL,
    container_id BIGINT NOT NULL,
    fill_level DOUBLE NOT NULL,
    fill_percentage DOUBLE NOT NULL,
    temperature DOUBLE NOT NULL,
    measurement_timestamp TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (sensor_id) REFERENCES sensors(id) ON DELETE RESTRICT,
    FOREIGN KEY (container_id) REFERENCES containers(id) ON DELETE RESTRICT,
    INDEX idx_sensor_id (sensor_id),
    INDEX idx_container_id (container_id),
    INDEX idx_measurement_timestamp (measurement_timestamp),
    INDEX idx_fill_percentage (fill_percentage)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

