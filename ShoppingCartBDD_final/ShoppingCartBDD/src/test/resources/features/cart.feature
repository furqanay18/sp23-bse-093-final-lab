@regression
Feature: Shopping Cart

  As a customer
  I want to manage my shopping cart
  So that I can purchase items easily

  @smoke
  Scenario: Add one item to the cart
    Given the cart is empty
    When the customer adds 1 "Pen"
    Then the cart should contain 1 "Pen"

  @smoke
  Scenario: Add the same item twice
    Given the cart is empty
    When the customer adds 1 "Pen"
    And the customer adds 1 "Pen"
    Then the cart should contain 2 "Pen"

  Scenario: Remove an item from the cart
    Given the cart contains 1 "Notebook"
    When the customer removes "Notebook"
    Then the cart should not contain "Notebook"

  Scenario: Empty cart total is zero
    Given the cart is empty
    Then the cart total should be $0

  Scenario: Subtotal of mixed items
    Given the cart is empty
    When the customer adds 2 "Pen"
    And the customer adds 1 "Notebook"
    Then the cart subtotal should be $9

  Scenario: Subtotal reported as a precise decimal value
    Given the cart is empty
    When the customer adds 3 "Pen"
    Then the cart subtotal should equal 6.0

  @smoke
  Scenario: Shipping is free for orders of $50 or more
    Given the cart is empty
    When the customer adds 1 "Headphones"
    Then shipping should be free

  Scenario: Shipping is charged for orders below $50
    Given the cart is empty
    When the customer adds 1 "Pen"
    Then shipping should cost $5

  @negative
  Scenario: Customer cannot add zero quantity
    Given the cart is empty
    When the customer adds 0 "Pen"
    Then the error message should be "Quantity must be at least 1"

  @negative
  Scenario: Customer cannot add more than ten units
    Given the cart contains 10 "Pen"
    When the customer adds 1 "Pen"
    Then the error message should be "Maximum quantity is 10"

  @negative
  Scenario: Customer cannot remove an item that is not in the cart
    Given the cart is empty
    When the customer removes "Pen"
    Then the error message should be "Item not found in cart"
