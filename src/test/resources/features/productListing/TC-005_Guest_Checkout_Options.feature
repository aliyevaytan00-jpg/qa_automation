Feature: TC-005 Guest checkout options
  As a shopper who is not signed in
  I want to see the available checkout options
  So I can choose how to continue

  Scenario: Show guest checkout, registration, and login
    Given the shopper has a book in the cart
    When the shopper accepts the terms and continues to checkout
    Then these checkout options are shown:
      | option         |
      | Guest checkout |
      | Registration   |
      | Login          |
