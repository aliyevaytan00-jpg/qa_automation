Feature: TC-037 Product details page navigation
  As a shopper
  I want product links to open the right details page
  So I can see the product information

  Scenario: Open a product details page from its name and image
    Given the shopper is on the Books product list
    When the shopper opens the Fiction product by its name
    Then the Fiction product details page is shown
    When the shopper returns to the Books product list
    And the shopper opens the Fiction product by its image
    Then the Fiction product details page is shown
