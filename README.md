# Projet JEE / JPA – Boutique de location de DVD

Projet DIC2 2026/2027 – École Polytechnique de Thiès (Dr Samba SIDIBE).

Après un crash de son serveur, une boutique de location de DVD doit restaurer sa base MySQL.
Le projet restaure les données, les exploite avec JPA, puis propose un nouveau modèle
Spring Boot capable de gérer plusieurs boutiques.

Le rapport complet est dans [`docs/rapport-projet-jpa-spring.pdf`](docs/rapport-projet-jpa-spring.pdf).

## Contenu du dépôt

| Dossier | Contenu |
| --- | --- |
| [`sql/`](sql) | Sauvegarde de la base : `01_schema.sql` (structure) et `02_data.sql` (données) |
| [`TestJpa/`](TestJpa) | **Partie I** – projet JPA standalone (EclipseLink) : entités générées et programme `MainListActeur` |
| [`DvdChaine/`](DvdChaine) | **Partie II** – projet Spring Boot : nouveau modèle multi-boutiques |
| [`docs/`](docs) | Rapport (PDF) et diagramme de la nouvelle base |

## Prérequis

- Java 25 et Maven (ou le wrapper `mvnw` fourni)
- MySQL accessible sur `localhost:3306` (ici un conteneur Docker nommé `mysql-jpa`)

## Partie I – Restaurer la base et lancer TestJpa

```bash
docker exec -i mysql-jpa mysql -u root -p<mot_de_passe> < sql/01_schema.sql
docker exec -i mysql-jpa mysql -u root -p<mot_de_passe> < sql/02_data.sql
```

Les scripts créent trois schémas : `client`, `boutique` et `stock`.
Ouvrir ensuite `TestJpa/pom.xml` dans IntelliJ, adapter les identifiants dans
`src/main/resources/META-INF/persistence.xml`, puis lancer `MainListActeur`.

## Partie II – Lancer DvdChaine

Adapter les identifiants dans `DvdChaine/src/main/resources/application.yaml`, puis :

```bash
cd DvdChaine
./mvnw spring-boot:run
```

Hibernate crée la base `dvd_chaine` et ses 17 tables (`ddl-auto: create`).
Le nouveau modèle (un seul schéma, identifiants `Long`, tarifs par boutique, clients
communs à toute la chaîne, transferts d'exemplaires) est présenté dans le rapport
et dans [`docs/dvd_chaine.png`](docs/dvd_chaine.png).
