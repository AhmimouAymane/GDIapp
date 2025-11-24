-- Script complet pour corriger toutes les tables
-- Exécutez ce script dans MySQL pour réinitialiser toutes les tables avec le bon schéma
-- ATTENTION: Cela supprimera toutes les données existantes!

USE waste_collection_db;

-- Désactiver temporairement les vérifications de clés étrangères
SET FOREIGN_KEY_CHECKS = 0;

-- Supprimer toutes les tables dans le bon ordre (celles avec clés étrangères en premier)
DROP TABLE IF EXISTS schedules;
DROP TABLE IF EXISTS collection_routes;
DROP TABLE IF EXISTS trucks;
DROP TABLE IF EXISTS drivers;

-- Recréer la table drivers
CREATE TABLE drivers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    numero_permis VARCHAR(50) NOT NULL UNIQUE,
    telephone VARCHAR(20) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    date_embauche DATE NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE'
);

CREATE INDEX idx_drivers_email ON drivers(email);
CREATE INDEX idx_drivers_numero_permis ON drivers(numero_permis);
CREATE INDEX idx_drivers_status ON drivers(status);

-- Recréer la table trucks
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

CREATE INDEX idx_trucks_immatriculation ON trucks(immatriculation);
CREATE INDEX idx_trucks_status ON trucks(status);

-- Recréer la table collection_routes
CREATE TABLE collection_routes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(200) NOT NULL,
    description VARCHAR(1000) NOT NULL,
    date_debut TIMESTAMP NOT NULL,
    date_fin DATETIME NULL,
    distance_estimee DOUBLE NOT NULL,
    duree_estimee INTEGER NOT NULL,
    nombre_conteneurs INTEGER,
    optimise BOOLEAN NOT NULL DEFAULT FALSE,
    driver_id BIGINT NOT NULL,
    truck_id BIGINT NOT NULL,
    CONSTRAINT fk_route_driver FOREIGN KEY (driver_id) REFERENCES drivers(id) ON DELETE RESTRICT,
    CONSTRAINT fk_route_truck FOREIGN KEY (truck_id) REFERENCES trucks(id) ON DELETE RESTRICT
);

CREATE INDEX idx_routes_driver_id ON collection_routes(driver_id);
CREATE INDEX idx_routes_truck_id ON collection_routes(truck_id);
CREATE INDEX idx_routes_optimise ON collection_routes(optimise);
CREATE INDEX idx_routes_date_debut ON collection_routes(date_debut);

-- Recréer la table schedules
CREATE TABLE schedules (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    date_heure_debut TIMESTAMP NOT NULL,
    date_heure_fin TIMESTAMP NOT NULL,
    notes VARCHAR(500),
    status VARCHAR(20) NOT NULL DEFAULT 'PLANNED',
    driver_id BIGINT NOT NULL,
    truck_id BIGINT NOT NULL,
    route_id BIGINT,
    CONSTRAINT fk_schedule_driver FOREIGN KEY (driver_id) REFERENCES drivers(id) ON DELETE RESTRICT,
    CONSTRAINT fk_schedule_truck FOREIGN KEY (truck_id) REFERENCES trucks(id) ON DELETE RESTRICT,
    CONSTRAINT fk_schedule_route FOREIGN KEY (route_id) REFERENCES collection_routes(id) ON DELETE SET NULL
);

CREATE INDEX idx_schedules_driver_id ON schedules(driver_id);
CREATE INDEX idx_schedules_truck_id ON schedules(truck_id);
CREATE INDEX idx_schedules_route_id ON schedules(route_id);
CREATE INDEX idx_schedules_status ON schedules(status);
CREATE INDEX idx_schedules_date_heure_debut ON schedules(date_heure_debut);

-- Réactiver les vérifications de clés étrangères
SET FOREIGN_KEY_CHECKS = 1;

-- Vérifier les tables
SHOW TABLES;
DESCRIBE drivers;
DESCRIBE trucks;
DESCRIBE collection_routes;
DESCRIBE schedules;

