// Part B - Task 1: Navigation tests
describe('Task 1 - Navigation', () => {
  beforeEach(() => {
    // Log in before each navigation test (kept inline so Task 1 is self-contained).
    cy.visit('/');
    cy.get('#user-name').type('standard_user');
    cy.get('#password').type('secret_sauce');
    cy.get('#login-button').click();
    cy.url().should('include', '/inventory.html');
  });

  it('Navigation Test 1: clicking a product opens its detail page', () => {
    cy.get('.inventory_item_name').first().then(($product) => {
      const name = $product.text();
      cy.wrap($product).click();

      cy.url().should('include', 'inventory-item.html');
      cy.get('.inventory_details_name').should('have.text', name);
    });
  });

  it('Navigation Test 2: visits products then cart in sequence', () => {
    cy.get('.title').should('have.text', 'Products');

    cy.get('.shopping_cart_link').click();
    cy.url().should('include', 'cart.html');
    cy.get('.title').should('have.text', 'Your Cart');
  });
});
