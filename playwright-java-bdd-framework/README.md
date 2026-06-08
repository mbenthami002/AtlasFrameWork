# Playwright Java BDD Framework

Framework d'automatisation professionnel basé sur **Java 17 + Playwright + Cucumber BDD + Rest-Assured + Allure**, conçu pour remplacer progressivement Selenium avec une architecture moderne, maintenable et industrialisable.

## Objectifs couverts

- Auto-wait Playwright, sans `Thread.sleep()`.
- Page Object Model strict : aucun sélecteur dans les steps.
- Exécution BDD Cucumber avec tags `@Smoke`, `@Regression`, `@Integration`, `@SprintXX`.
- Authentification optimisée via `storageState`.
- Couche API centralisée avec Rest-Assured.
- Rapports HTML, JSON, JUnit et Allure.
- Traces, screenshots et vidéos sur échec.
- CI prête pour Jenkins, GitLab CI et GitHub Actions.
- Dossier `mcp/` prévu pour connecter des outils AI/MCP : API, DB, logs, analyse de failure.

## Prérequis

- Java 17+
- Maven 3.9+
- Node.js non obligatoire pour Playwright Java

## Installation

```bash
mvn clean test -DskipTests
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
```

## Exécution

```bash
# Smoke tests
mvn clean test -Dcucumber.filter.tags="@Smoke"

# Regression
mvn clean test -Dcucumber.filter.tags="@Regression"

# API / Integration
mvn clean test -Dcucumber.filter.tags="@Integration"

# Navigateur visible
mvn clean test -Dheadless=false
```

## Configuration

Les variables principales sont dans `src/test/resources/config/application.properties`.
Elles peuvent être surchargées par variable système Maven :

```bash
mvn test -Dbase.url=https://demo.playwright.dev -Dbrowser=chromium -Dheadless=true
```

## Rapports

- Cucumber HTML : `target/cucumber-report.html`
- JSON : `target/cucumber.json`
- JUnit : `target/cucumber.xml`
- Allure :

```bash
mvn allure:serve
```

## Structure

```text
src/test/java/com/company/project
├── api          # Client REST centralisé
├── assertions   # Assertions métier réutilisables
├── core         # BrowserManager, Config, ScenarioContext
├── hooks        # Before/After Cucumber
├── pages        # Page Object Model
├── runners      # Runner Cucumber JUnit Platform
├── steps        # Step Definitions
└── utils        # TestDataFactory, helpers
```

## Roadmap de migration recommandée

1. P1 : setup framework, browser manager, auth storageState, CI skeleton.
2. P2 : smoke suite, pages critiques, reporting HTML/JUnit.
3. P3 : BDD complet, API Rest-Assured, contrats JSON schema.
4. P4 : MCP / AI failure analysis / self-healing locator strategy.
5. P5 : parallélisation, sharding, formation équipe, retrait Selenium.
