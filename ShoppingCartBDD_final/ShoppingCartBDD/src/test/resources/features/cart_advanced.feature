@regression
Feature: Advanced Shopping Cart
  Data-driven scenarios covering discount codes, shipping boundaries,
  data tables and a custom money parameter type.

  Background:
    Given an empty cart

  @smoke
  Scenario: Add several items using a data table
    When the customer adds these items:
      | item       | quantity |
      | Pen        | 3        |
      | Notebook   | 2        |
      | Headphones | 1        |
    Then the subtotal should be $76.00
    And the total should be $76.00

  @regression
  Scenario Outline: Discount codes and shipping boundaries
    When the customer puts <pen> "Pen" in the cart
    And the customer puts <notebook> "Notebook" in the cart
    And the customer puts <backpack> "Backpack" in the cart
    And the customer puts <headphones> "Headphones" in the cart
    And the customer applies the code "<code>"
    Then the outcome should be "<outcome>"

    Examples:
      | pen | notebook | backpack | headphones | code   | outcome      |
      | 0   | 0        | 0        | 1          | SAVE10 | $54.00       |
      | 2   | 7        | 0        | 1          | SAVE20 | $99.00       |
      | 0   | 0        | 1        | 1          | SAVE20 | $80.00       |
      | 0   | 0        | 0        | 1          | BOGUS  | Invalid code |
      | 0   | 9        | 0        | 0          | NONE   | $50.00       |
      | 0   | 0        | 0        | 1          | NONE   | $60.00       |

  @smoke
  Scenario: A valid discount reduces the payable total
    When the customer adds 1 "Headphones"
    And the customer applies the code "SAVE10"
    Then the total should be $54.00

  @negative
  Scenario: An unknown discount code is rejected
    When the customer adds 1 "Pen"
    And the customer applies the code "FIVEOFF"
    Then the error message should be "Invalid code"
