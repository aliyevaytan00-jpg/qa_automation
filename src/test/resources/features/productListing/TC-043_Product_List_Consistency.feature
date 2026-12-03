Feature: TC-043 Product list consistency
  As a shopper
  I want sorting to keep the same products in the category
  So no products are added or lost

  Scenario: Keep the same products after sorting
    Given the shopper is on the Books product list
    When the shopper saves the product names in the list
    And the shopper sorts products from low to high price
    Then the product names are unchanged
    When the shopper sorts products from high to low price
    Then the product names are unchanged
