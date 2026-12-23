# SauceDemo Cypress E2E Tests

This project runs Cypress end-to-end tests against [saucedemo.com](https://www.saucedemo.com). Run the commands below from this project folder.

## Prerequisites

- Node.js 18 or newer
- npm (included with Node.js)

Check the installed versions:

```text
node -v
npm -v
```

## First-time setup

Install the project dependencies:

```text
npm install
```

## Run the tests

Open the interactive Cypress runner:

```text
npm run cypress:open
```

Run all tests headlessly in the terminal:

```text
npm run cypress:run
```

Run one spec file, for example the login tests:

```text
npx cypress run --spec "cypress/e2e/login.cy.js"
```

Run only the Task 1 specs:

```text
npx cypress run --spec "cypress/e2e/login.cy.js,cypress/e2e/navigation.cy.js,cypress/e2e/form.cy.js"
```

Run only the Task 2 specs:

```text
npx cypress run --spec "cypress/e2e/assertions.cy.js,cypress/e2e/aliases.cy.js,cypress/e2e/commands.cy.js"
```

## Project structure and specs

```text
saucedemo-cypress/
├── cypress.config.js
└── cypress/
    ├── e2e/
    │   ├── aliases.cy.js      # Task 2: saves and reuses an element alias.
    │   ├── assertions.cy.js   # Task 2: checks visibility, text, attributes, and nonexistence.
    │   ├── commands.cy.js     # Task 2: tests the custom login command and logout.
    │   ├── form.cy.js         # Task 1: completes checkout and checks the confirmation.
    │   ├── login.cy.js        # Task 1: tests successful login and login validation errors.
    │   └── navigation.cy.js   # Task 1: tests product details and navigation to the cart.
    └── support/
        ├── commands.js        # Defines the reusable custom login command.
        └── e2e.js             # Loads Cypress support commands before specs run.
```
