Feature: TC-042 Discounted products
  As a shopper
  I want discounted products sorted by their current price
  So I can compare their prices correctly

  Scenario: Sort discounted products by current selling price
    Given the shopper is on the Books product list
    And the Health Book and Fiction products have a discount
    When the shopper sorts products from low to high price
    Then products are sorted by their current selling price from low to high
    When the shopper sorts products from high to low price
    Then products are sorted by their current selling price from high to low
