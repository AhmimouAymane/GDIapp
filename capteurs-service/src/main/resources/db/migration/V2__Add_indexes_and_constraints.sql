-- Migration 2 : Ajout d'indexes et contraintes supplémentaires
-- Version: 2.0
-- Description: Optimisation des performances avec des index supplémentaires

-- Index composite pour les recherches de localisation
-- Note: Flyway ne réexécute pas les migrations déjà appliquées, donc pas besoin de IF NOT EXISTS
CREATE INDEX idx_location_city_postal ON locations(city, postal_code);

-- Index pour les conteneurs pleins (recherche fréquente)
CREATE INDEX idx_container_full ON containers(container_type, current_level, capacity);

-- Index pour les mesures récentes
CREATE INDEX idx_measurements_recent ON measurements(container_id, measurement_timestamp DESC);

-- Index pour les capteurs par type et état
CREATE INDEX idx_sensor_type_active ON sensors(sensor_type, is_active);

