# Warden

Scanner de sécurité web en ligne de commande, écrit en Java.

Warden analyse une URL cible et détecte les failles courantes : headers de sécurité manquants, certificat SSL expiré ou mal configuré, vulnérabilités XSS basiques, ports ouverts inattendus. Il produit un rapport clair, classé par niveau de sévérité.

## Ce que Warden n'est pas

Warden est un outil pédagogique, focalisé sur la détection automatique de failles courantes. Il ne remplace pas un outil professionnel complet comme OWASP ZAP ou Burp Suite.

## Fonctionnalités

- Détection des headers de sécurité manquants (CSP, X-Frame-Options, HSTS...)
- Vérification du certificat SSL/TLS (expiration, protocole obsolète)
- Détection de failles XSS basiques dans les formulaires
- Scan des ports ouverts courants

## Prérequis

- Java 17+
- Maven 3.8+

## Installation

```bash
git clone https://github.com/clarkhawk/warden.git
cd warden
mvn clean install
```

## Utilisation

```bash
java -jar target/warden.jar https://example.com
java -jar target/warden.jar https://example.com --verbose
```

## Structure du projet

```
.
├── docs
│   ├── dev
│   │   ├── API.md
│   │   ├── ARCHITECTURE.md
│   │   └── CONTRIBUTING.md
│   └── user
│       ├── GETTING_STARTED.md
│       └── USAGE.md
├── pom.xml
├── README.md
├── src
│   └── main
│       ├── java
│       │   └── warden
│       │       ├── checks
│       │       ├── console
│       │       │   └── Banner.java
│       │       ├── core
│       │       ├── report
│       │       └── Warden.java
│       └── resources
│           └── banner.txt
└── target
```

## Avertissement légal

Warden ne doit être utilisé que sur des cibles dont vous avez l'autorisation explicite de tester. L'usage non autorisé est illégal.

## Auteurs

Projet réalisé à trois dans le cadre d'un apprentissage de Java.

## Licence

MIT
