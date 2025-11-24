-- Solution simple : Supprimer et recréer la table trucks
-- Exécutez ces commandes une par une dans MySQL

USE waste_collection_db;

-- Étape 1 : Vérifier les contraintes existantes (optionnel, pour information)
-- SELECT CONSTRAINT_NAME, TABLE_NAME 
-- FROM information_schema.KEY_COLUMN_USAGE 
-- WHERE REFERENCED_TABLE_NAME = 'trucks' AND TABLE_SCHEMA = 'waste_collection_db';

-- Étape 2 : Supprimer les contraintes si elles existent (ignorez les erreurs si elles n'existent pas)
SET FOREIGN_KEY_CHECKS = 0;

-- Étape 3 : Supprimer la table trucks
DROP TABLE IF EXISTS trucks;

-- Étape 4 : Recréer la table avec le bon schéma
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

-- Étape 5 : Recréer les index
CREATE INDEX idx_trucks_immatriculation ON trucks(immatriculation);
CREATE INDEX idx_trucks_status ON trucks(status);

-- Étape 6 : Réactiver les vérifications de clés étrangères
SET FOREIGN_KEY_CHECKS = 1;

-- Étape 7 : Recréer les contraintes de clé étrangère (si les tables référencées existent)
ALTER TABLE collection_routes 
    ADD CONSTRAINT fk_route_truck 
    FOREIGN KEY (truck_id) REFERENCES trucks(id) ON DELETE RESTRICT;

ALTER TABLE schedules 
    ADD CONSTRAINT fk_schedule_truck 
    FOREIGN KEY (truck_id) REFERENCES trucks(id) ON DELETE RESTRICT;

