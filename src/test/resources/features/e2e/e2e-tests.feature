Feature: End-to-End (E2E) Test Scenarios

  Background:
    Given User navigates to SauceDemo website

  Scenario: Complete purchase flow with single product
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    Then User should be logged in successfully
    And Inventory page should be displayed
    
    When User adds "Sauce Labs Backpack" to cart
    And Cart badge should show 1 item
    
    When User clicks cart icon
    Then Product should appear in cart
    And Cart item count should be 1
    
    When User clicks checkout button
    And User enters first name as "John"
    And User enters last name as "Doe"
    And User enters postal code as "12345"
    And User clicks continue button
    
    Then Order summary should be displayed
    And Cart total should be visible
    
    When User can complete purchase
    Then Order confirmation should be displayed
    And Success message should contain "Thank you"

  Scenario: Complete purchase flow with multiple products
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    Then User should be logged in successfully
    
    When User adds "Sauce Labs Backpack" to cart
    And User adds "Sauce Labs Bike Light" to cart
    And User adds "Sauce Labs Bolt T-Shirt" to cart
    
    Then Cart badge should show 3 items
    
    When User clicks cart icon
    Then Cart item count should be 3
    
    When User clicks checkout button
    And User enters first name as "Jane"
    And User enters last name as "Smith"
    And User enters postal code as "54321"
    And User clicks continue button
    
    Then Order summary should be displayed
    And User can complete purchase
    Then Order should be successful

  Scenario: E2E - Add, remove, and re-add products
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    When User adds "Sauce Labs Backpack" to cart
    Then Cart badge should show 1 item
    
    When User removes "Sauce Labs Backpack" from cart
    Then Cart badge should not be visible
    
    When User adds "Sauce Labs Backpack" to cart
    Then Cart badge should show 1 item
    
    When User adds "Sauce Labs Bike Light" to cart
    Then Cart badge should show 2 items

  Scenario: E2E - Sorting and filtering verification
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    When User clicks on sort dropdown
    And User selects "Name (A to Z)" option
    Then Products should be sorted alphabetically by name
    
    When User clicks on sort dropdown
    And User selects "Price (low to high)" option
    Then Products should be sorted by price in ascending order
    
    When User clicks on sort dropdown
    And User selects "Price (high to low)" option
    Then Products should be sorted by price in descending order

  Scenario: E2E - Continue shopping after cart review
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    When User adds "Sauce Labs Backpack" to cart
    And User clicks cart icon
    Then Cart item count should be 1
    
    When User clicks continue shopping button
    Then Inventory page should be displayed
    
    When User adds "Sauce Labs Bike Light" to cart
    Then Cart badge should show 2 items

  Scenario: E2E - Multiple checkout attempts
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    # First product purchase
    When User adds "Sauce Labs Backpack" to cart
    And User clicks cart icon
    And User clicks checkout button
    And User enters first name as "John"
    And User enters last name as "Doe"
    And User enters postal code as "12345"
    And User clicks continue button
    Then Order summary should be displayed
    
    When User can complete purchase
    Then Order should be successful

  Scenario: E2E - Full customer journey with product browsing
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    When User is on inventory page
    Then User should see at least 6 products
    And Product names should be visible
    
    When User clicks on sort dropdown
    And User selects "Price (low to high)" option
    Then Products should be sorted by price in ascending order
    
    When User adds first visible product to cart
    And User adds third visible product to cart
    And User clicks cart icon
    
    Then Cart item count should be 2
    When User clicks checkout button
    And User enters first name as "Test"
    And User enters last name as "User"
    And User enters postal code as "99999"
    And User clicks continue button
    
    Then Order summary should be displayed
    When User can complete purchase
    Then Order should be successful
