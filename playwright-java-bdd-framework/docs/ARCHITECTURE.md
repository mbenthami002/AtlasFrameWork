# Architecture cible

## Principes

- Les scénarios Gherkin restent lisibles par la MOA et la MOE.
- Les steps ne contiennent pas de sélecteurs techniques.
- Les Page Objects exposent uniquement des actions métier.
- La couche API est centralisée et réutilisable dans les tests E2E.
- Les hooks prennent en charge le cycle navigateur, les traces, les screenshots et les vidéos.

## Stratégie de tags

| Tag | Usage |
| --- | --- |
| `@Smoke` | Exécution rapide CI |
| `@Regression` | Suite complète |
| `@Integration` | API / middleware / contrats |
| `@SprintXX` | Tests du sprint courant |
| `@Negative` | Cas d'erreur contrôlés |

## Standards locators

Ordre de priorité :

1. `getByRole()` avec nom accessible.
2. `getByLabel()` pour les champs.
3. `data-testid` stable.
4. CSS uniquement si nécessaire.
5. XPath à éviter sauf cas exceptionnel.
