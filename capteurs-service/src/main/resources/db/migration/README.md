# Migrations de Base de Données avec Flyway

Ce répertoire contient les scripts de migration SQL pour la base de données du service des capteurs.

## Structure des migrations

Les fichiers de migration suivent la convention de nommage Flyway :
- `V{version}__{description}.sql`
- Exemple : `V1__Initial_schema.sql`

## Scripts de migration disponibles

### V1__Initial_schema.sql
Migration initiale qui crée toutes les tables de base :
- `locations` : Géolocalisation des conteneurs
- `containers` : Conteneurs de déchets
- `sensors` : Capteurs IoT
- `measurements` : Mesures de remplissage

### V2__Add_indexes_and_constraints.sql
Ajout d'indexes supplémentaires pour optimiser les performances des requêtes fréquentes.

## Comment créer une nouvelle migration

1. Créez un nouveau fichier dans ce répertoire avec le format :
   ```
   V{numéro_version}__{description}.sql
   ```
   Exemple : `V3__Add_alert_table.sql`

2. Numérotez les versions de manière séquentielle (1, 2, 3, ...)

3. Écrivez votre script SQL dans le fichier

4. Au prochain démarrage de l'application, Flyway exécutera automatiquement la nouvelle migration

## Commandes Flyway utiles

### Vérifier l'état des migrations
```bash
mvn flyway:info
```

### Appliquer les migrations manuellement
```bash
mvn flyway:migrate
```

### Valider les migrations
```bash
mvn flyway:validate
```

## Configuration

La configuration Flyway se trouve dans `application.properties` :
- `spring.flyway.enabled=true` : Active Flyway
- `spring.flyway.locations=classpath:db/migration` : Répertoire des migrations
- `spring.flyway.baseline-on-migrate=true` : Crée une baseline si nécessaire
- `spring.flyway.validate-on-migrate=true` : Valide les migrations avant exécution

## Notes importantes

⚠️ **Ne modifiez jamais une migration déjà exécutée** : Créez toujours une nouvelle migration pour les modifications.

⚠️ **Testez vos migrations** : Testez toujours vos scripts SQL avant de les ajouter au projet.

⚠️ **Ordre d'exécution** : Les migrations sont exécutées dans l'ordre des numéros de version.

