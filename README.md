# Shopping portal BDD tests (automationexercise.com)

Cucumber + Selenium + PicoContainer tests for the registration and sign in / sign out
capabilities of https://www.automationexercise.com/

## Structure
- `src/test/resources/features/shop` - feature files (registration, sign in / sign out)
- `src/test/java/test/ShoppingPortal/pages` - Page Objects
- `src/test/java/test/ShoppingPortal/steps` - Step definitions and Hooks
- `src/test/java/test/ShoppingPortal/context` - TestContext shared between steps via PicoContainer
- `src/test/java/test/ShoppingPortal/runner` - TestRunner

## Run
- IntelliJ: right-click `src/test/java/test/ShoppingPortal/runner/TestRunner.java` -> Run
- Maven: `mvn test`
- Only smoke tests: `mvn test -Dcucumber.filter.tags="@smoke"`

Report: `target/shop-cucumber-report.html`
