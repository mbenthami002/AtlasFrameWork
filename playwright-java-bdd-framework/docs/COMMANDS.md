# Commandes utiles

```bash
mvn clean test -Dcucumber.filter.tags="@Smoke"
mvn clean test -Dcucumber.filter.tags="@Regression"
mvn clean test -Dcucumber.filter.tags="@Integration"
mvn clean test -Dbrowser=firefox -Dheadless=false
mvn allure:serve
```

## Debug

- Traces : `target/traces/*.zip`
- Screenshots : `target/screenshots/*.png`
- Vidéos : `target/videos/`
