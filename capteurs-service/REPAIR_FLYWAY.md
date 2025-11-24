# Instructions pour réparer Flyway

## Problème
La migration V2 a échoué et Flyway bloque l'exécution de l'application.

## Solution

### Étape 1 : Se connecter à MySQL
Connectez-vous à votre base de données MySQL :
```bash
mysql -u root -p
```

### Étape 2 : Sélectionner la base de données
```sql
USE capteurs_db;
```

### Étape 3 : Vérifier l'état des migrations
```sql
SELECT * FROM flyway_schema_history ORDER BY installed_rank;
```

### Étape 4 : Supprimer l'enregistrement de la migration V2 échouée
```sql
DELETE FROM flyway_schema_history 
WHERE version = '2' AND success = 0;
```

### Étape 5 : Vérifier que la suppression a fonctionné
```sql
SELECT * FROM flyway_schema_history ORDER BY installed_rank;
```

### Étape 6 : Relancer l'application
Après avoir nettoyé l'historique, relancez l'application. Flyway réexécutera automatiquement la migration V2 corrigée.

## Alternative : Utiliser Maven Flyway Repair

Vous pouvez aussi utiliser la commande Maven pour réparer Flyway :
```bash
mvn flyway:repair
```

Mais cette commande nécessite que la configuration de la base de données soit accessible depuis Maven.

