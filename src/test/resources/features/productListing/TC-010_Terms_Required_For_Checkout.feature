Feature: TC-010 Terms are required for checkout
  As a shopper
  I want the site to require agreement to its terms
  So checkout cannot continue without agreement

  Scenario: Stop checkout when terms are not accepted
    Given the shopper has a book in the cart
    When the shopper tries to continue without accepting the terms
    Then the site asks the shopper to accept the terms
