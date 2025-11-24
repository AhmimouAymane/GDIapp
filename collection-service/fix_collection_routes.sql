-- Fix collection_routes table: Remove 'name' column and ensure 'nom' exists
-- Exécutez ces commandes dans MySQL

USE waste_collection_db;

-- Désactiver temporairement les vérifications de clés étrangères
SET FOREIGN_KEY_CHECKS = 0;

-- Supprimer la table collection_routes
DROP TABLE IF EXISTS collection_routes;

-- Recréer la table avec le bon schéma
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

-- Recréer les index
CREATE INDEX idx_routes_driver_id ON collection_routes(driver_id);
CREATE INDEX idx_routes_truck_id ON collection_routes(truck_id);
CREATE INDEX idx_routes_optimise ON collection_routes(optimise);
CREATE INDEX idx_routes_date_debut ON collection_routes(date_debut);

-- Réactiver les vérifications de clés étrangères
SET FOREIGN_KEY_CHECKS = 1;

