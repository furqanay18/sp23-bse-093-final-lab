// Part B - Task 2: Alias practice
describe('Task 2 - Aliases', () => {
  beforeEach(() => {
    cy.visit('/');
  });

  it('saves the username field as an alias and reuses it', () => {
    cy.get('#user-name').as('usernameField');

    cy.get('@usernameField').type('standard_user');
    cy.get('@usernameField').should('have.value', 'standard_user');
  });
});
