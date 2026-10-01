# Warden

## Outil de pentesting modulaire, orienté audit de sécurité

Warden est un projet de sécurité offensive et d'audit de vulnérabilités conçu comme un outil CLI modulaire, capable de regrouper plusieurs types d'analyses et d'attaques en un seul environnement cohérent.

L'objectif est simple : fournir un outil complet d'audit et de pentesting, structuré par modules, avec une logique de plugin ou d'extension permettant d'ajouter facilement de nouveaux modules selon le type d'évaluation à réaliser.

Warden est pensé pour couvrir plusieurs domaines du pentest, sans dépendre d'un seul script monolithique. Son architecture vise à séparer les domaines de travail comme :

- reconnaissance et enumeration
- tests web et vulnérabilités applicatives
- brute-force et tests d'authentification
- audit de services réseau
- détection et validation de failles
- génération de rapports et export de résultats

---

## Pourquoi Warden ?

Les outils de pentesting sont souvent très spécialisés :

- Nikto pour les scans web
- Hydra pour le brute-force
- Nmap pour la reconnaissance réseau
- des outils spécifiques pour le test de services, les CMS, etc.

Warden ambitionne de centraliser cette logique dans une plateforme unique, cohérente et extensible.

Au lieu d'avoir une multitude d'outils indépendants, l'idée est d'avoir :

- une interface unifiée en ligne de commande
- des modules dédiés à chaque domaine de test
- un moteur central pour la configuration, le lancement, la collecte et le reporting
- une architecture facilement évolutive selon les besoins d'un audit réel

---

## Objectifs du projet

- offrir une CLI puissante et lisible
- organiser les fonctionnalités par modules
- standardiser les conventions de test et de sortie
- faciliter l'ajout de nouveaux modules
- conserver une logique orientée audit et sécurité éthique
- produire des rapports exploitables pour les tests de sécurité

---

## Architecture prévue

Warden est conçu autour d'une architecture modulaire par type d'attaque :

```text
warden/
├── cli/                  # point d'entrée CLI
├── core/                 # moteur principal, configuration, logs
├── modules/              # modules de test par catégorie
│   ├── recon/
│   ├── web/
│   ├── auth/
│   ├── network/
│   └── reporting/
├── utils/                # outils partagés
├── data/                 # wordlists, payloads, templates
├── tests/                # tests unitaires / validations
├── requirements.txt      # dépendances Python
├── README.md
└── warden.py             # script principal
```

Les modules peuvent être ajoutés indépendamment sans casser le reste du projet :

- recon : découverte de cible, port scan, identification de services
- web : scan d'applications web, vulnérabilités HTTP, tests de flux
- auth : brute-force, vérification d'authentification, test d'authentification
- network : services, sockets, protocoles, inspecteurs divers
- reporting : génération de rapports, export JSON/HTML/TXT

---

## Modules visés

### 1. Reconnaissance
- identification de cibles
- enumeration d'host et de services
- détection de ports ouverts
- reconnaissance de technologies et de composants

### 2. Audit web
- détection de vulnérabilités HTTP/HTTPS
- tests de présence de fichiers sensibles
- scan de headers et de configuration
- identification de CMS / frameworks / composants

### 3. Authentification et brute-force
- tests de login
- recherche de comptes faibles
- validation de méthodes d'authentification
- support de wordlists et d'attaque ciblée

### 4. Réseau et services
- scan de services
- détection de ports et de versions
- validation de configuration réseau

### 5. Reporting
- synthèse des résultats
- export des données dans plusieurs formats
- structuration des preuves d'audit

---

## Installation

### Prérequis

- Python 3.10+
- pip
- accès réseau si des outils externes sont utilisés
- éventuelles dépendances système selon les modules activés

### Cloner le projet

```bash
git clone https://github.com/clarkhawk/warden.git
cd warden
```

### Installer les dépendances

```bash
python -m venv .venv
source .venv/bin/activate  # Linux/macOS
# ou .venv\Scripts\activate  # Windows
pip install -r requirements.txt
```

---

## Utilisation CLI

### Aide générale

```bash
python warden.py --help
```

### Exemple : scanner web

```bash
python warden.py scan web --target https://example.com
```

### Exemple : reconnaissance de cible

```bash
python warden.py recon --target 192.168.1.0/24
```

### Exemple : bruteforce ciblé

```bash
python warden.py auth brute --target http://target.local --user admin --wordlist wordlists/common.txt
```

### Exemple : génération de rapport

```bash
python warden.py report --format json --output results/report.json
```

---

## Exemple de workflow d'audit

```bash
python warden.py recon --target 10.0.0.15
python warden.py scan web --target http://10.0.0.15
python warden.py auth brute --target http://10.0.0.15 --user admin --wordlist wordlists/rockyou.txt
python warden.py report --format html --output audits/rapport.html
```

Cette logique permet d'enchaîner les phases classiques d'un audit :

1. découverte
2. reconnaissance
3. scan technique
4. validation des vulnérabilités
5. rapport final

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
- architecture modulaire
- premier module de reconnaissance
- module web basique
- génération de logs et de sortie structurée

### Version intermédiaire
- moteur de plugins
- support multi-cibles
- fichier de configuration centralisé
- rapports détaillés
- support de wordlists et templates de test

### Version longue terme
- modules avancés de scan
- gestion de résultats persistants
- export enrichi
- intégration de workflows de test automatisés
- grande extensibilité pour l'audit de production

---

## Contribution

Les contributions sont les bienvenues.

Si tu veux participer au projet :

- ouvre une issue pour proposer une fonctionnalité
- crée une branche de travail
- implémente le module ou l'amélioration
- ajoute ou mets à jour les tests
- soumets une pull request avec une description claire

---

## Licence

Ce projet est développé dans une logique de sécurité éthique et de recherche. La licence exacte doit être définie selon le contexte du dépôt. Par défaut, il est conseillé d'utiliser une licence open source compatible avec l'usage de sécurité et la contribution communautaire.

---

## Résumé

Warden vise à devenir un outil d'audit et de pentesting modulaire, orienté CLI, avec une architecture pensée pour la flexibilité, l'extensibilité et le travail par domaine technique.

C'est un projet ambitieux : il cherche à rassembler des capacités de test et de détection de vulnérabilités sous une seule interface structurée, tout en restant clair, maintenable et évolutif.

---

## À propos du projet

Warden est un projet de sécurité et d'audit de vulnérabilités, développé pour assister les tests de sécurité de manière structurée, modulaire et orientée résultats.

Le but n'est pas d'être un simple script isolé, mais une base solide pour un framework d'audit complet et extensible.
