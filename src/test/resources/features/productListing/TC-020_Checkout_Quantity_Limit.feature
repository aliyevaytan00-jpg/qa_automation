Feature: TC-020 Checkout with 101 items
  As a logged-in shopper
  I want to continue checkout with 101 items
  So I can purchase a large quantity of a product

  Scenario: Continue checkout with 101 items in the cart
    Given the shopper is logged in
    And the shopper is on the Books product list
    And the shopper opens the Fiction product details
    And the shopper adds the current product to the cart
    And the shopper opens the shopping cart
    And the shopper changes the product quantity to 101 and updates the cart
    Then the cart quantity is 101
    When the shopper accepts the terms
    And the shopper clicks checkout
    Then the checkout page is shown
