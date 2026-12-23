// Part B - Task 2: Using the custom login() command
describe('Task 2 - Custom Command', () => {
  it('logs in using the custom login() command', () => {
    cy.login('standard_user', 'secret_sauce');

    cy.url().should('include', '/inventory.html');
    cy.get('.title').should('have.text', 'Products');
  });

  it('logs out and returns to the login page', () => {
    cy.login('standard_user', 'secret_sauce');

    cy.get('#react-burger-menu-btn').click();
    cy.get('#logout_sidebar_link').click();

    cy.get('#login-button').should('be.visible');
    cy.url().should('eq', 'https://www.saucedemo.com/');
  });
});
