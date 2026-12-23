# Shopping Cart BDD Testing

Behaviour Driven Development for a Shopping Cart system, built with Cucumber 7,
Gherkin, Java 17, Maven and JUnit 5. Task 1 covers Gherkin and Cucumber basics;
Task 2 makes the suite data-driven, organised and easy to run in parts.

## Technologies Used
- Java 17
- Apache Maven
- Cucumber 7.20.1 (java, junit-platform-engine, picocontainer)
- JUnit 5 (jupiter + platform-suite)
- Gherkin

## Project Structure
```
ShoppingCartBDD/
├── pom.xml
├── ReadME.MD
├── COMMANDS.md                         # Task 2E - custom commands (tags)
├── reports/                            # Task 2F - where HTML/JSON reports go
└── src/
    ├── main/java/shop/
    │   └── Cart.java                   # System Under Test (all business logic)
    └── test/
        ├── java/shop/
        │   ├── World.java              # Shared state (picocontainer) - Task 2G
        │   ├── Hooks.java              # @Before/@After/@AfterStep - Task 2D
        │   ├── CartStepDefinitions.java      # Task 1 steps
        │   ├── AdvancedStepDefinitions.java  # Task 2 steps (DataTable, @ParameterType, discounts)
        │   └── RunCucumberTest.java    # @Suite runner
        └── resources/
            ├── features/
            │   ├── cart.feature          # Task 1 scenarios
            │   └── cart_advanced.feature # Task 2 scenarios
            └── junit-platform.properties # Task 2E/2F defaults + reporting
```
Task 1 and Task 2 feature files and step definitions are kept separate.

## System Under Test - Business Rules
Catalogue: Pen $2, Notebook $5, Backpack $40, Headphones $60.
1. Quantity must be at least 1 (`Quantity must be at least 1`).
2. Maximum 10 of any one item (`Maximum quantity is 10`); adding an existing item increases its quantity.
3. Discount codes: `SAVE10` = 10% off any subtotal; `SAVE20` = 20% off when the subtotal is $100 or more; any other code gives `Invalid code`.
4. Shipping is $5, but free when the discounted subtotal is $50 or more.

## Setup (Task 1A)
Requires JDK 17+ and Maven 3.9+.
```
java -version
mvn -version
```

## Running
Run all tests:
```
mvn clean test
```
See `COMMANDS.md` for running/excluding scenarios by tag.

## What Task 1 covers
- **1A Setup** - Maven project with Cucumber + JUnit 5; `RunCucumberTest` annotated with `@Suite`, `@IncludeEngines("cucumber")`, `@SelectClasspathResource("features")`.
- **1B Feature file** - `cart.feature` with a feature description and 8 positive scenarios (add one, add same twice, remove, empty total, mixed subtotal, precise decimal subtotal, shipping free, shipping charged) using Given/When/Then/And.
- **1C Step definitions** - `CartStepDefinitions` using Cucumber Expressions `{int}`, `{string}` and `{double}`, state held in the shared `World`, with steps reused across many scenarios (well over 8 reuses).
- **1D Implementation** - all logic lives in `Cart.java`; step classes stay thin.
- **1E Negative scenarios** - quantity 0, an eleventh unit, and removing an item that is not present.

## What Task 2 covers
- **2A Background & Scenario Outline** - `cart_advanced.feature` has a `Background` that starts from an empty cart and a `Scenario Outline` with a 6-row `Examples` table covering `SAVE10`, `SAVE20` at $99 and $100, an invalid code, and both sides of the $50 shipping boundary.
- **2B Data Table** - `the customer adds these items:` reads an `io.cucumber.datatable.DataTable` with `asMaps()` (item / quantity columns).
- **2C Custom Parameter Type** - a `{money}` `@ParameterType` (parses `$12.50`) used in two steps (`the subtotal should be {money}`, `the total should be {money}`).
- **2D Hooks** - `Hooks.java` with `@Before` (fresh cart), `@After` (clean up) and `@AfterStep` (attach a message to the `Scenario` when it fails).
- **2E Tags & Configuration** - scenarios tagged `@smoke`, `@regression`, `@negative`; tag commands in `COMMANDS.md`; defaults in `junit-platform.properties`.
- **2F Reporting** - `cucumber.plugin` produces HTML and JSON reports under `target/cucumber-reports/`.
- **2G Shared State & Expected Errors** - `cucumber-picocontainer` injects the shared `World` (cart + caught exception) into every step class; the cart throws on invalid input and scenarios assert on the error message.

## Something difficult and how it was solved
The trickiest part of Task 2 was making one Scenario Outline cover both numeric
totals and an expected error ("Invalid code") from the same Examples table. A
single `Then` step normally asserts one kind of result, and a row that adds "0"
of an item also broke, because the cart rightly rejects a quantity below 1. I
solved it with two small design choices: a dedicated outline step
(`the customer puts <n> "Item" in the cart`) that simply skips an item when its
quantity is 0, and a flexible `the outcome should be "<outcome>"` step that
treats a value starting with `$` as an expected total and anything else as an
expected error message. This kept the discount and shipping logic entirely
inside `Cart.java` while letting one readable table exercise discounts, the
$100 SAVE20 threshold, the $50 shipping boundary and the invalid-code path
together.
