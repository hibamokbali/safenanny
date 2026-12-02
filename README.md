# SafeNanny : plateforme de mise en relation parents et baby-sitters

Projet d'intégration réalisé à l'ISET Charguia. SafeNanny permet aux parents de trouver une baby-sitter de confiance près de chez eux, de réserver une garde et d'évaluer la prestation.

## Architecture

![Architecture de SafeNanny](docs/architecture.png)

Le back-end Spring Boot est organisé en couches : **controllers** (API REST), **services** (chacun derrière son interface), **repositories** (Spring Data JPA) et **entities**.

## Fonctionnalités

- **Parents** : recherche de baby-sitters sur une carte interactive (Leaflet), réservation, fiches enfants, avis
- **Baby-sitters** : profil, documents justificatifs, séances de garde, qualifications
- **Administrateur** : validation des comptes et traitement des signalements
- Messagerie, paiements et signalements

## Technologies

- **Front-end** : Angular, Leaflet ([dépôt du front-end](https://github.com/hibamokbali/safenanny-front))
- **Back-end** : Spring Boot (Java), Spring Data JPA
- **Base de données** : PostgreSQL

## Lancer le back-end

Créer une base PostgreSQL `safenanny`, renseigner le mot de passe dans `src/main/resources/application.properties`, puis :
```bash
./mvnw spring-boot:run
```

## Équipe

**Hiba MEGUEBLI** et **Lina OUALI**, étudiantes à l'ISET Charguia · [LinkedIn de Hiba](https://www.linkedin.com/in/hiba-meguebli-dev)
