# Shopping Cart BDD Tests

This project tests shopping-cart behavior with Java, Maven, Cucumber 7, and JUnit 5. Run the commands below from this project folder.

## Prerequisites

- JDK 17 or newer
- Maven 3.9 or newer

Check that Java and Maven are installed:

```text
java -version
mvn -version
```

## Run the tests

Run the complete test suite:

```text
mvn clean test
```

Run the Task 1 feature file:

```text
mvn test "-Dcucumber.features=src/test/resources/features/cart.feature"
```

Run the Task 2 feature file:

```text
mvn test "-Dcucumber.features=src/test/resources/features/cart_advanced.feature"
```

Run scenarios by tag:

```text
mvn test "-Dcucumber.filter.tags=@smoke"
```

```text
mvn test "-Dcucumber.filter.tags=@regression"
```

```text
mvn test "-Dcucumber.filter.tags=@negative"
```

Run all scenarios except those tagged `@negative`:

```text
mvn test "-Dcucumber.filter.tags=not @negative"
```

## Cucumber reports

After a test run, the HTML and JSON reports are generated here:

- HTML: `target/cucumber-reports/report.html`
- JSON: `target/cucumber-reports/report.json`

Open `target/cucumber-reports/report.html` in a web browser to view the HTML report.

## Project structure

```text
ShoppingCartBDD/
├── pom.xml
├── src/
│   ├── main/java/shop/
│   │   └── Cart.java                         # Shopping-cart data and business rules.
│   └── test/
│       ├── java/shop/
│       │   ├── AdvancedStepDefinitions.java  # Task 2 steps for tables, discounts, and money values.
│       │   ├── CartStepDefinitions.java      # Task 1 steps for cart actions and assertions.
│       │   ├── Hooks.java                    # Creates and cleans cart state around scenarios.
│       │   ├── RunCucumberTest.java          # JUnit 5 suite entry point for Cucumber.
│       │   └── World.java                    # Shares scenario state between step definitions.
│       └── resources/
│           ├── features/
│           │   ├── cart.feature              # Task 1 cart scenarios.
│           │   └── cart_advanced.feature     # Task 2 data-driven and discount scenarios.
│           └── junit-platform.properties     # Cucumber glue and report configuration.
└── target/                                   # Maven build output and generated reports.
```
