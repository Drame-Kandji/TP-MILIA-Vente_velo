# Vente de vélos – Projet JPA

API REST Spring Boot (Spring Data JPA + MySQL) sur deux bases existantes : `production` et `vente`.
Projet Master MILIA – Web Services.

## Prérequis

- Java 25
- MySQL 8
- Maven : inutile de l'installer, le projet contient le wrapper `./mvnw`

## 1. Restaurer les bases

Avec le fichier de sauvegarde fourni :

```bash
mysql -u root -p < sauvegarde.sql
```

Vérification :

```sql
SHOW DATABASES;   -- production et vente doivent apparaître
```

## 2. Créer l'utilisateur MySQL

L'application se connecte avec le compte `velo`, qui doit avoir accès aux deux bases :

```sql
CREATE USER 'velo'@'localhost' IDENTIFIED BY 'votre_mot_de_passe';
GRANT ALL PRIVILEGES ON production.* TO 'velo'@'localhost';
GRANT ALL PRIVILEGES ON vente.* TO 'velo'@'localhost';
```

## 3. Lancer l'application

Le mot de passe n'est pas écrit dans le code : il est lu dans la variable d'environnement `DB_PASSWORD`.

```bash
DB_PASSWORD=votre_mot_de_passe ./mvnw spring-boot:run
```

Dans IntelliJ : *Run > Edit Configurations > Environment variables* : `DB_PASSWORD=votre_mot_de_passe`.

L'application démarre sur http://localhost:8080.

## 4. Endpoints

| Méthode | URL         | Résultat                                          |
|---------|-------------|---------------------------------------------------|
| GET     | `/employes` | Liste des employés (magasin, manager)             |
| GET     | `/produits` | Liste des produits (marque, catégorie, prix)      |
| GET     | `/stocks`   | Stock restant par produit (somme sur les magasins) |

Exemple :

```bash
curl http://localhost:8080/employes
```

Documentation et test dans le navigateur (Swagger) : http://localhost:8080/swagger-ui.html

## 5. Résultats attendus

- `/employes` : 10 employés, le premier est Fabiola Jackson (Santa Cruz Bikes), sans manager
- `/produits` : 321 produits, le premier est « Trek 820 - 2016 » à 379.99
- `/stocks` : 321 lignes, total 13511, 8 produits à 0

## 6. Tests

Les tests lisent la base sans la modifier :

```bash
DB_PASSWORD=votre_mot_de_passe ./mvnw test
```

## Organisation du code

```
sn.milia.vente_velos
├── entity       entités JPA (Personne, Adresse, clés composées StockId et ArticleCommandeId)
├── repository   requêtes JPQL (join fetch, LEFT JOIN)
├── service      couche service (@Transactional en lecture seule)
├── controller   controllers REST
└── dto          records renvoyés en JSON
```

La base n'est jamais modifiée par l'application : il n'y a pas de génération de schéma (`ddl-auto`).
