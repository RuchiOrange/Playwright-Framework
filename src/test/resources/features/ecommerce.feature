Feature: SauceDemo shopping experience
  As a customer
  I want to shop for products
  So that I can complete an order

  Scenario: Login successfully
    Given user opens the SauceDemo website
    When user logs in with username "standard_user" and password "secret_sauce"
    Then products page should be displayed

  Scenario: Login with invalid credentials
    Given user opens the SauceDemo website
    When user logs in with username "invalid_user" and password "wrong_password"
    Then login error should contain "Username and password do not match"

  Scenario: Add product to cart and verify it
    Given user opens the SauceDemo website
    When user logs in with username "standard_user" and password "secret_sauce"
    Then products page should be displayed
    When user adds "Sauce Labs Backpack" to cart
    Then cart badge should show 1 item
    When user opens the cart
    Then cart should contain "Sauce Labs Backpack"

  Scenario: Complete checkout successfully
    Given user opens the SauceDemo website
    When user logs in with username "standard_user" and password "secret_sauce"
    And user adds "Sauce Labs Backpack" to cart
    And user opens the cart
    And user proceeds to checkout and enters "Ruchi" "Sethi" and postal code "122001"
    And user completes the order
    Then order confirmation should display "Thank you for your order!"
