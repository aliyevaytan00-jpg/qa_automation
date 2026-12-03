Feature: TC-041 Identical prices
  As a shopper
  I want all products to remain visible when sorting
  So products with the same price are not lost or repeated

  Scenario: Keep all products with identical prices when sorting
    Given the shopper is on the Books product list
    And at least two products have the same price
    When the shopper sorts products from low to high price
    Then the products are sorted from low to high price
    And the product list has not changed
    When the shopper sorts products from high to low price
    Then the products are sorted from high to low price
    And the product list has not changed
