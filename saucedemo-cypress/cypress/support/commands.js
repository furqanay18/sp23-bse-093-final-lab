// Task 2 - Custom command.
// Reusable login() so specs don't repeat the username/password/submit steps.
Cypress.Commands.add('login', (username, password) => {
  cy.visit('/');
  cy.get('#user-name').clear().type(username);
  cy.get('#password').clear().type(password);
  cy.get('#login-button').click();
});
