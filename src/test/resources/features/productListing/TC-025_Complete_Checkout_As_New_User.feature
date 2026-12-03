Feature: TC-025 Complete checkout as a newly registered user
  As a new shopper
  I want to register and complete checkout
  So I can place an order

  Scenario: Register a new account and place an order
    Given the shopper has a book in the cart
    When the shopper accepts the terms and continues to checkout
    And the shopper registers a new account and returns to checkout
    Then the billing address step is shown
    When the shopper enters valid billing address details and continues:
      | field      | value          |
      | first name | Aytan          |
      | last name  | Test           |
      | city       | Riga           |
      | address    | Test Street 1  |
      | postal code| LV-1010        |
      | phone      | 20000000       |
      | country    | Latvia         |
    Then the shipping address step is shown
    When the shopper selects shipping and payment methods and confirms the order
    Then the order confirmation is shown
