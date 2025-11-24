-- Script de réparation pour la migration V2
-- À exécuter manuellement dans MySQL si la migration V2 a échoué
-- 
-- Ce script supprime l'enregistrement de la migration V2 de la table flyway_schema_history
-- pour permettre à Flyway de réexécuter la migration corrigée

-- ATTENTION : Exécutez ce script UNIQUEMENT si la migration V2 a échoué
-- et que vous avez corrigé le fichier V2__Add_indexes_and_constraints.sql

-- Supprimer l'enregistrement de la migration V2 si elle existe et a échoué
DELETE FROM flyway_schema_history 
WHERE version = '2' 
  AND success = 0;

-- Vérifier l'état des migrations
SELECT * FROM flyway_schema_history ORDER BY installed_rank;

