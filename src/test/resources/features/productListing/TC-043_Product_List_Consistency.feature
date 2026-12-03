Feature: TC-043 Product list consistency
  As a shopper
  I want sorting to keep the same products in the category
  So no products are added or lost

  Scenario Outline: Keep the same products after sorting
    Given the shopper is on the Books product list
    When the shopper saves the product names in the list
    And the shopper sorts products from <direction> price
    Then the products are sorted from <direction> price
    And the product names are unchanged

    Examples:
      | direction  |
      | low to high|
      | high to low|
