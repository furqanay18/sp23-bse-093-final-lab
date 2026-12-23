// Part B - Task 1: Form test
describe('Task 1 - Form', () => {
  beforeEach(() => {
    cy.visit('/');
    cy.get('#user-name').type('standard_user');
    cy.get('#password').type('secret_sauce');
    cy.get('#login-button').click();
  });

  it('Form Test 1: completing the checkout form shows a confirmation', () => {
    cy.get('[data-test="add-to-cart-sauce-labs-backpack"]').click();
    cy.get('.shopping_cart_link').click();
    cy.get('[data-test="checkout"]').click();

    cy.get('#first-name').type('Ada');
    cy.get('#last-name').type('Lovelace');
    cy.get('#postal-code').type('54000');
    cy.get('#continue').click();
    cy.get('#finish').click();

    cy.get('.complete-header')
      .should('be.visible')
      .and('have.text', 'Thank you for your order!');
  });
});
