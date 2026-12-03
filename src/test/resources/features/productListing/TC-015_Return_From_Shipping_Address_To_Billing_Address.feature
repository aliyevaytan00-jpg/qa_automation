Feature: TC-015 Return from shipping address to billing address
  As a logged-in shopper
  I want to return to the billing address step
  So I can check or edit my billing details

  Scenario: Keep billing details when returning from shipping
    Given the shopper is logged in
    And the shopper has a book in the cart
    When the shopper accepts the terms and continues to checkout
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
    When the shopper returns to the billing address step
    Then the billing address details are unchanged and editable
