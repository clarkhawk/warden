# Warden

## Outil d'audit et de pentesting modulaire, orienté sécurité

Warden est un outil CLI complet et autonome conçu pour réaliser des audits de sécurité et des tests de pénétration. Son architecture modulaire permet d'organiser les différents domaines d'analyse sous une seule interface unifiée, sans dépendre d'outils externes.

L'objectif est simple : fournir un outil complet et structuré couvrant tous les domaines du pentesting dans un seul environnement cohérent.

Warden couvre plusieurs domaines du pentesting à travers ses propres modules :

- reconnaissance et énumération
- tests web et vulnérabilités applicatives
- brute-force et tests d'authentification
- audit de services réseau
- détection et validation de failles
- génération de rapports et export de résultats

---

## Pourquoi Warden ?

Les outils de pentesting classiques sont souvent fragmentés et spécialisés :

- Nikto pour les scans web
- Hydra pour le brute-force
- Nmap pour la reconnaissance réseau
- des outils spécifiques pour le test de services, les CMS, etc.

Cela oblige les auditeurs à jongler avec une multitude d'outils, de formats de sortie différents et de workflows désynchronisés.

**Warden centralise ces capacités dans un seul outil complet** offrant :

- une interface unifiée en ligne de commande
- des modules intégrés dédiés à chaque domaine de test
- un moteur central cohérent pour la configuration, le lancement et le reporting
- une architecture facilement évolutive selon les besoins d'un audit réel

---

## Objectifs du projet

- fournir un outil complet et autonome pour l'audit de sécurité
- offrir une CLI puissante et lisible
- organiser les fonctionnalités par modules thématiques
- standardiser les conventions de test et de sortie
- faciliter l'ajout de nouveaux modules
- conserver une logique orientée audit et sécurité éthique
- produire des rapports exploitables pour les tests de sécurité

---

## Architecture prévue

Warden est conçu autour d'une architecture modulaire par domaine de test :

```text
warden/
├── src/
│   ├── main/java/com/warden/
│   │   ├── cli/                  # point d'entrée CLI
│   │   ├── core/                 # moteur principal, configuration, logs
│   │   ├── modules/              # modules de test par domaine
│   │   │   ├── recon/            # reconnaissance et énumération
│   │   │   ├── web/              # audit applicatif web
│   │   │   ├── auth/             # brute-force et authentification
│   │   │   ├── network/          # audit de services réseau
│   │   │   └── reporting/        # génération de rapports
│   │   └── utils/                # outils partagés
│   └── test/java/com/warden/     # tests unitaires
├── data/                         # wordlists, payloads, templates
├── pom.xml                       # configuration Maven
├── README.md
└── Warden.java                   # classe principale
```

Les modules sont indépendants et peuvent être développés/étendus sans impacter le reste du projet :

- **recon** : découverte de cible, énumération de services, identification de ports ouverts et technologies
- **web** : scan d'applications web, détection de vulnérabilités HTTP/HTTPS, tests de flux applicatif
- **auth** : brute-force, vérification d'authentification, validation de méthodes d'accès
- **network** : audit de services réseau, détection de versions, inspection de protocoles
- **reporting** : génération de rapports, export JSON/HTML/TXT, structuration des preuves

---

## Modules visés

### 1. Reconnaissance
- identification et énumération de cibles
- détection de ports ouverts et de services actifs
- identification de technologies et de versions
- cartographie de l'infrastructure

### 2. Audit web
- détection de vulnérabilités HTTP/HTTPS
- tests de présence de fichiers sensibles
- analyse de headers et de configuration
- identification de CMS, frameworks et composants vulnérables

### 3. Authentification et brute-force
- tests de login et d'authentification
- recherche de comptes et de mots de passe faibles
- validation de méthodes d'authentification
- support de wordlists personnalisées et d'attaques ciblées

### 4. Réseau et services
- audit de services réseau actifs
- détection de ports et de versions de services
- analyse de configuration réseau
- validation de sécurité des protocoles

### 5. Reporting
- synthèse des résultats d'audit
- export des données dans plusieurs formats (JSON, HTML, TXT)
- structuration des preuves et des vulnérabilités trouvées
- génération de rapports d'audit complets

---

## Installation

### Prérequis

- Java 25+
- Maven 3.8.1+
- accès réseau pour les tests
- éventuelles dépendances système selon les modules activés

### Cloner le projet

```bash
git clone https://github.com/clarkhawk/warden.git
cd warden
```

### Construire le projet

```bash
mvn clean install
```

### Exécuter Warden

```bash
mvn exec:java -Dexec.mainClass="com.warden.Warden"
```

---

## Utilisation CLI

### Aide générale

```bash
java -jar warden.jar --help
```

### Exemple : scanner web

```bash
java -jar warden.jar scan web --target https://example.com
```

### Exemple : reconnaissance de cible

```bash
java -jar warden.jar recon --target 192.168.1.0/24
```

### Exemple : brute-force ciblé

```bash
java -jar warden.jar auth brute --target http://target.local --user admin --wordlist wordlists/common.txt
```

### Exemple : génération de rapport

```bash
java -jar warden.jar report --format json --output results/report.json
```

---

## Exemple de workflow d'audit

```bash
java -jar warden.jar recon --target 10.0.0.15
java -jar warden.jar scan web --target http://10.0.0.15
java -jar warden.jar auth brute --target http://10.0.0.15 --user admin --wordlist wordlists/rockyou.txt
java -jar warden.jar report --format html --output audits/rapport.html
```

Cette logique permet d'enchaîner les phases classiques d'un audit de sécurité :

1. découverte et reconnaissance
2. scan technique approfondi
3. validation des vulnérabilités
4. tests d'authentification
5. rapport final d'audit

---

## Sécurité et usage responsable

Warden est un outil de sécurité conçu dans un cadre éthique.

Il ne doit être utilisé que dans les cas suivants :

- tests de sécurité réalisés avec autorisation explicite
- audits autorisés sur des environnements maîtrisés
- labos de sécurité et environnements de formation
- démonstrations légales et pédagogiques

L'usage non autorisé de ce type d'outil est illégal et dangereux.

---

## Roadmap

### Version courte terme
- mise en place de la CLI principale
- architecture modulaire de base
- premier module de reconnaissance fonctionnel
- module web basique
- génération de logs et de sortie structurée

### Version intermédiaire
- moteur de plugins pour extensibilité
- support multi-cibles et batch
- fichier de configuration centralisé
- rapports détaillés et exploitables
- support de wordlists et templates de test

### Version longue terme
- modules avancés de scan (vulnérabilités spécifiques, exploits)
- persistence et historique des résultats
- export enrichi avec preuves et évidence
- workflows de test automatisés
- grande extensibilité pour l'audit en production

---

## Contribution

Les contributions sont les bienvenues.

Si tu veux participer au projet :

- ouvre une issue pour proposer une fonctionnalité ou signaler un bug
- crée une branche de travail
- implémente le module ou l'amélioration
- ajoute ou mets à jour les tests
- soumets une pull request avec une description claire

---

## Licence

Ce projet est développé dans une logique de sécurité éthique et de recherche. La licence sera définie selon le contexte du dépôt et les besoins du projet.

---

## Résumé

Warden est un outil d'audit et de pentesting complet, modulaire et autonome. Son architecture CLI cohérente centralise les capacités de test dans un seul environnement structuré, sans dépendre d'outils externes.

C'est un projet ambitieux : il fournit une base solide pour réaliser des audits de sécurité complets et professionnels, de manière organisée et extensible.
