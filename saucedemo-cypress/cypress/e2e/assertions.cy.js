// Part B - Task 2: Assertion practice (three assertion types) + negative assertion
describe('Task 2 - Assertions', () => {
  beforeEach(() => {
    // beforeEach hook: visit the site before every test in this spec.
    cy.visit('/');
  });

  it("be.visible: the login button is visible", () => {
    cy.get('#login-button').should('be.visible');
  });

  it("have.text: the logo reads 'Swag Labs'", () => {
    cy.get('.login_logo').should('have.text', 'Swag Labs');
  });

  it("have.attr: the password field has type 'password'", () => {
    cy.get('#password').should('have.attr', 'type', 'password');
  });

  it("not.exist: the inventory list is absent before logging in", () => {
    cy.get('.inventory_list').should('not.exist');
  });
});
