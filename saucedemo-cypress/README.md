# SauceDemo Cypress E2E Tests (Part B)

End-to-End UI tests written with [Cypress](https://www.cypress.io/) against the
public demo site **https://www.saucedemo.com**. This repository covers Part B,
Task 1 (functional UI tests) and Task 2 (assertions, aliases, custom commands).

> Test credentials (`standard_user` / `secret_sauce`) are the site's own public
> demo credentials, published by SauceDemo for automation practice.

## Prerequisites
- Node.js 18 or later (includes npm)
- A desktop browser (Cypress ships Electron; Chrome/Edge also work)

## Setup
```
npm install
```
This downloads Cypress and its browser binary.

## Project Structure
```
saucedemo-cypress/
├── cypress.config.js          # baseUrl + spec pattern
├── package.json
├── README.md
└── cypress/
    ├── support/
    │   ├── e2e.js             # loads custom commands
    │   └── commands.js        # Task 2 - custom login() command
    └── e2e/
        ├── login.cy.js        # Task 1 - 3 login tests
        ├── navigation.cy.js   # Task 1 - 2 navigation tests
        ├── form.cy.js         # Task 1 - 1 form test
        ├── assertions.cy.js   # Task 2 - 3 assertion types + negative assertion
        ├── aliases.cy.js      # Task 2 - alias practice
        └── commands.cy.js     # Task 2 - custom command usage
```
Task 1 and Task 2 spec files are kept separate.

## Running the Tests

Open the interactive runner (pick a browser, watch tests run):
```
npm run cypress:open
```

Run everything headlessly in the terminal:
```
npm run cypress:run
```

Run a single spec, e.g. only the login tests:
```
npx cypress run --spec "cypress/e2e/login.cy.js"
```

Run only the Task 1 specs:
```
npx cypress run --spec "cypress/e2e/{login,navigation,form}.cy.js"
```

Run only the Task 2 specs:
```
npx cypress run --spec "cypress/e2e/{assertions,aliases,commands}.cy.js"
```

## What Task 1 covers
- **Login Test 1** – valid login lands on `/inventory.html` with the "Products" title.
- **Login Test 2** – wrong password shows the error message.
- **Login Test 3** – empty fields show the "Username is required" validation message.
- **Navigation Test 1** – clicking a product opens its detail page and the heading matches.
- **Navigation Test 2** – visits the products page then the cart page, asserting each heading.
- **Form Test 1** – fills the checkout form and asserts the "Thank you for your order!" confirmation.

Every test uses `cy.visit()`, `cy.get()` and `cy.should()`.

## What Task 2 covers
- **Assertion practice** – three assertion types on three different elements:
  `should('be.visible')`, `should('have.text', ...)`, `should('have.attr', ...)`.
- **Negative assertion** – `should('not.exist')` for the inventory list before login.
- **Alias practice** – `cy.get(...).as('usernameField')` then `cy.get('@usernameField')`.
- **Custom command** – `cy.login(username, password)` defined in `cypress/support/commands.js`.
- **beforeEach hook** – `assertions.cy.js` and `aliases.cy.js` use `beforeEach(() => cy.visit('/'))`.

## Screenshots
Run `npm run cypress:run` and capture the passing terminal summary. You can also
add `cy.screenshot()` inside any test, or find automatic failure screenshots and
run videos under `cypress/screenshots/` and `cypress/videos/` after a headless run.

## One thing that was difficult, and how it was solved (Task 2)
The trickiest part was making the navigation and detail-page assertions reliable
without hard-coding a product name. The first product's text is dynamic, so
asserting the detail heading against a literal string would be brittle. I solved
it by capturing the element's text at click time with `.then(($product) => ...)`,
storing it in a variable, and then asserting the detail page's heading equals
that captured value. Aliases helped in the same spirit: saving an element with
`.as()` and re-querying it with `@alias` avoids stale references after the DOM
updates, which made the reusable-element tests stable. Writing the `login()`
custom command then removed the repeated username/password/submit steps from
every spec, which made the whole suite shorter and easier to read.
