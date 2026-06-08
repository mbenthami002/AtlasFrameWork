# Roadmap de migration Selenium vers Playwright

## P1 — Setup & Fondations

- Créer le projet Maven.
- Installer Playwright Java.
- Mettre en place BrowserManager, Hooks, configuration centralisée.
- Ajouter le pipeline CI skeleton.
- Créer 2 scénarios smoke pilotes.

## P2 — Smoke Suite

- Migrer les pages critiques en POM.
- Stabiliser les locators.
- Activer HTML + JUnit reports.
- Lancer la suite à chaque MR.

## P3 — BDD + API

- Centraliser Rest-Assured dans `api/`.
- Ajouter les contrats JSON Schema.
- Chaîner les tests API avec les tests E2E.

## P4 — AI / MCP

- Ajouter un serveur MCP pour exposer API, DB, logs et traces.
- Produire une analyse automatique des échecs.
- Identifier les locators fragiles.

## P5 — Scale & Fin

- Activer parallélisation et sharding.
- Former l'équipe.
- Décommissionner Selenium progressivement.
