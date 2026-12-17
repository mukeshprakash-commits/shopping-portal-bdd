# Shopping portal BDD tests

Cucumber + Selenium + PicoContainer tests for the registration and sign-in/sign-out
capabilities of the "My Store" practice shop.

## Run
- IntelliJ: right-click `src/test/java/com/shop/runner/TestRunner.java` → Run
- Maven: `mvn test`
- Only smoke tests: `mvn test -Dcucumber.filter.tags="@smoke"`
- Another browser / headless: `mvn test -Dbrowser=firefox -Dheadless=true`

Report: `target/cucumber-report.html`

## Site
`automationpractice.com` is offline. `config.properties` points to the replacement clone
`http://www.automationpractice.pl/`. Change `baseUrl` there if your mentor gives another address.
