Feature: TC-037 Product details page navigation
  As a shopper
  I want product links to open the right details page
  So I can see the product information

  Scenario Outline: Open a product details page from its name or image
    Given the shopper is on the Books product list
    When the shopper opens the <product> product by its <link>
    Then the <product> product details page is shown

    Examples:
      | product | link  |
      | Fiction | name  |
      | Fiction | image |
