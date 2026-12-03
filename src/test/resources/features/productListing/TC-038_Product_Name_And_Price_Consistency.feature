Feature: TC-038 Product name and price consistency
  As a shopper
  I want product details to match the product list
  So I can trust the product information

  Scenario Outline: Product name and price match between list and details
    Given the shopper is on the Books product list
    When the shopper opens the <product> product details
    Then the product name matches the list
    And the product price matches the list

    Examples:
      | product     |
      | Fiction     |
      | Health Book |
