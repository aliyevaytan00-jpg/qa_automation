Feature: TC-020 Checkout quantity limit
  As a logged-in shopper
  I want the cart to reject a quantity above its limit
  So I cannot continue checkout with too many items

  Scenario: Block checkout with 101 items in the cart
    Given the shopper is logged in
    And the shopper is on the Books product list
    When the shopper opens the Fiction product details
    And the shopper adds the current product to the cart
    And the shopper opens the shopping cart
    When the shopper changes the product quantity to 101 and updates the cart
    Then the cart shows a quantity limit warning
    When the shopper accepts the terms
    And the shopper clicks checkout
    Then checkout is blocked and the shopper stays in the cart
