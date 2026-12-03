Feature: TC-042 Discounted products
  As a shopper
  I want discounted products sorted by their current price
  So I can compare their prices correctly

  Scenario Outline: Sort discounted products by current selling price
    Given the shopper is on the Books product list
    And these products have discounts:
      | product     |
      | Health Book |
      | Fiction     |
    When the shopper sorts products from <direction> price
    Then the products are sorted from <direction> price

    Examples:
      | direction  |
      | low to high|
      | high to low|
