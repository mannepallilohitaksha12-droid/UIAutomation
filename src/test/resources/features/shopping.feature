Feature: SauceDemo Shopping Test Cases

  Background:
    Given User navigates to SauceDemo website
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    Then User should be logged in successfully

  Scenario: View products on inventory page
    When User is on inventory page
    Then User should see at least 6 products
    And Product names should be visible

  Scenario: Add single product to cart
    When User adds "Sauce Labs Backpack" to cart
    Then Cart badge should show 1 item
    And Product should appear in cart

  Scenario: Add multiple products to cart
    When User adds "Sauce Labs Backpack" to cart
    And User adds "Sauce Labs Bike Light" to cart
    And User adds "Sauce Labs Bolt T-Shirt" to cart
    Then Cart badge should show 3 items

  Scenario: Remove product from cart
    When User adds "Sauce Labs Backpack" to cart
    And User removes "Sauce Labs Backpack" from cart
    Then Cart badge should not be visible
    And Remove button should change to Add to Cart

  Scenario: Complete purchase with checkout
    When User adds "Sauce Labs Backpack" to cart
    And User adds "Sauce Labs Bike Light" to cart
    And User clicks cart icon
    And User clicks checkout button
    And User enters first name as "John"
    And User enters last name as "Doe"
    And User enters postal code as "12345"
    And User clicks continue button
    Then Order summary should be displayed
    And User can complete purchase

  Scenario: Sort products by name
    When User clicks on sort dropdown
    And User selects "Name (A to Z)" option
    Then Products should be sorted alphabetically by name

  Scenario: Filter products by price
    When User clicks on sort dropdown
    And User selects "Price (low to high)" option
    Then Products should be sorted by price in ascending order
