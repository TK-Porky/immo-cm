# ImmoCM - Gestion d'agence immobilière

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Jakarta EE](https://img.shields.io/badge/Jakarta%20EE-10-blue.svg)](https://jakarta.ee/)

Application Jakarta EE 10 de gestion d'agence immobilière pour le marché camerounais.

## Fonctionnalités

- **Gestion des biens immobiliers** (appartements, maisons, terrains)
- **Suivi des clients et agents** immobiliers
- **Recherche avancée** par ville, type de bien, prix
- **Interface utilisateur** moderne en français
- **Support des paiements mobiles** (MTN Mobile Money, Orange Money)
- **Architecture multi-couches** robuste et scalable

## Stack technique

| Couche        | Technologie                                    |
|---------------|------------------------------------------------|
| Backend       | Jakarta EE 10 - EJB 4, JPA 3, JAX-RS 3        |
| Frontend      | Jakarta Faces 4 (JSF), PrimeFaces             |
| Persistance   | JPA / EclipseLink, PostgreSQL                  |
| Build         | Maven multi-module                             |
| Packaging     | EAR (WildFly 30+ / GlassFish 7+)              |
| Tests         | JUnit 5, Mockito                               |

## Structure des modules

```
immo-cm/
├── immo-cm-common/      DTOs, Enums, Exceptions partagées
├── immo-cm-backend/     Entités JPA, EJBs, REST (JAX-RS)
├── immo-cm-frontend/    Backing beans JSF, vues XHTML, ressources web
└── immo-cm-ear/         Assemblage EAR déployable
```

## Prérequis

- **Java 17** ou supérieur
- **Apache Maven** 3.8+
- **WildFly 30+** ou **GlassFish 7+**
- **PostgreSQL** 12+

## Installation et Configuration

### 1. Cloner le projet
```bash
git clone https://github.com/TK-Porky/immo-cm.git
cd immo-cm
```

### 2. Configurer la base de données
```sql
-- Créer la base de données
CREATE DATABASE immo_cm;

-- Créer l'utilisateur (optionnel)
CREATE USER immo_cm_user WITH PASSWORD 'votre_mot_de_passe';
GRANT ALL PRIVILEGES ON DATABASE immo_cm TO immo_cm_user;
```

### 3. Configurer le datasource
Dans `immo-cm-ear/src/main/application/META-INF/persistence.xml` :
```xml
<property name="jakarta.persistence.jdbc.url" value="jdbc:postgresql://localhost:5432/immo_cm"/>
<property name="jakarta.persistence.jdbc.user" value="immo_cm_user"/>
<property name="jakarta.persistence.jdbc.password" value="votre_mot_de_passe"/>
```

### 4. Compiler et déployer
```bash
# Compiler tous les modules
mvn clean install

# Déployer sur WildFly (serveur local)
mvn wildfly:deploy -pl immo-cm-ear

# Ou déployer manuellement le fichier .ear généré
# Target : immo-cm-ear/target/immo-cm-ear-1.0.0-SNAPSHOT.ear
```

### 5. Accéder à l'application
- **URL de l'application** : http://localhost:8080/immo-cm-frontend/
- **Console d'administration WildFly** : http://localhost:9990/

## Contexte métier

- **Devise** : FCFA (XAF)
- **Villes cibles** : Yaoundé, Douala, Bafoussam
- **Paiements** : MTN Mobile Money, Orange Money
- **Langue de l'interface** : Français

## Aperçu de l'interface

*(Captures bientôt disponible)*

### Tableau de bord principal
![Tableau de bord](docs/images/dashboard.png)

### Gestion des biens
![Gestion des biens](docs/images/properties.png)

### Fiche client
![Fiche client](docs/images/client-profile.png)

## Tests

```bash
# Exécuter tous les tests
mvn test

# Exécuter les tests d'un module spécifique
mvn test -pl immo-cm-backend
```

## Développement

### Structure des packages
- `cm.immo.backend.entity` - Entités JPA
- `cm.immo.backend.service` - Services métier (EJB)
- `cm.immo.backend.rest` - Endpoints REST (JAX-RS)
- `cm.immo.frontend.controller` - Backing beans JSF
- `cm.immo.common.dto` - Objets de transfert de données

### Conventions de codage
- **Langage** : Français pour les commentaires et messages utilisateur
- **Formatage** : 4 espaces, pas de tabulations
- **Validation** : Annotations Bean Validation obligatoires

## Contribuer

1. Fork le projet
2. Créer une branche de fonctionnalité (`git checkout -b feature/nouvelle-fonctionnalite`)
3. Committer vos changements (`git commit -am 'Ajouter nouvelle fonctionnalité'`)
4. Pousser vers la branche (`git push origin feature/nouvelle-fonctionnalite`)
5. Créer une Pull Request

## Licence

Ce projet est sous licence MIT - voir le fichier [LICENSE](LICENSE) pour les détails.

## Contact

- **Projet** : [ImmoCM](https://github.com/TK-Porky/immo-cm)
- **Issues** : [GitHub Issues](https://github.com/TK-Porky/immo-cm/issues)

## Remerciements

- Jakarta EE community
- WildFly team
- Contributors et testeurs
