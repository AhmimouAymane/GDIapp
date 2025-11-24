-- Script SQL pour réparer l'historique Flyway
-- Exécutez ce script dans MySQL pour nettoyer l'historique de la migration V2 échouée

USE capteurs_db;

-- Vérifier l'état actuel des migrations
SELECT * FROM flyway_schema_history ORDER BY installed_rank;

-- Supprimer l'enregistrement de la migration V2 échouée
DELETE FROM flyway_schema_history 
WHERE version = '2' AND success = 0;

-- Vérifier que la suppression a fonctionné
SELECT * FROM flyway_schema_history ORDER BY installed_rank;

-- Si des index partiels ont été créés, vous pouvez les supprimer manuellement :
-- DROP INDEX IF EXISTS idx_location_city_postal ON locations;
-- DROP INDEX IF EXISTS idx_container_full ON containers;
-- DROP INDEX IF EXISTS idx_measurements_recent ON measurements;
-- DROP INDEX IF EXISTS idx_sensor_type_active ON sensors;

