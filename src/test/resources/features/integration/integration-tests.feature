Feature: Integration Tests - Testing Component Interactions

  Background:
    Given User navigates to SauceDemo website

  Scenario: Integration - Login to Cart to Checkout flow
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    Then Login should succeed
    And Session should be established
    
    When User adds "Sauce Labs Backpack" to cart
    And User adds "Sauce Labs Bike Light" to cart
    
    Then Cart count should be updated in UI
    And Session should contain cart items
    
    When User clicks cart icon
    Then Cart page should load correctly
    And Cart items should match session data
    
    When User clicks checkout button
    Then Checkout form should appear
    And Form should be pre-populated with session data if available

  Scenario: Integration - Authentication and Authorization
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    Then User session token should be created
    And User should have access to inventory page
    
    When User accesses cart page
    Then User should have access to cart
    
    When User accesses checkout page
    Then User should have access to checkout

  Scenario: Integration - Inventory and Cart Synchronization
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    When User adds "Sauce Labs Backpack" to cart
    Then Inventory page should reflect product as "in cart"
    And Cart badge should update
    
    When User removes "Sauce Labs Backpack" from cart
    Then Inventory page should reflect product as "not in cart"
    And Cart badge should disappear

  Scenario: Integration - Product Data Consistency
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    When User retrieves product list from inventory
    And User adds "Sauce Labs Backpack" to cart
    And User clicks cart icon
    Then Product data in cart should match inventory data
    And Product price should match across pages

  Scenario: Integration - Multiple User Sessions
    # First user session
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    Then User session should be created with unique ID
    
    When User adds "Sauce Labs Backpack" to cart
    Then Cart should contain 1 item in this session
    
    # Simulate another user session (in real scenario with multiple browsers)
    When Second user navigates to SauceDemo website
    And Second user enters username as "problem_user"
    And Second user enters password as "secret_sauce"
    And Second user clicks login button
    
    Then First user session should remain intact
    And First user cart should still have 1 item
    And Second user session should be separate

  Scenario: Integration - Data Persistence Across Pages
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    When User adds "Sauce Labs Backpack" to cart
    And User adds "Sauce Labs Bike Light" to cart
    And User clicks cart icon
    And User clicks checkout button
    And User enters first name as "John"
    And User enters last name as "Doe"
    And User enters postal code as "12345"
    And User clicks continue button
    
    Then Checkout data should persist
    When User goes back to cart
    And User returns to checkout
    Then Checkout data should be preserved

  Scenario: Integration - Error Handling Across States
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    When User adds "Sauce Labs Backpack" to cart
    And User clicks cart icon
    And User clicks checkout button
    And User enters invalid first name as "<script>"
    And User enters last name as "Doe"
    And User enters postal code as "12345"
    And User clicks continue button
    
    Then System should handle error gracefully
    And User should remain on checkout page
    And Error message should be displayed appropriately

  Scenario: Integration - Cart Item Update and Persistence
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    When User adds "Sauce Labs Backpack" to cart
    And User navigates away and returns to inventory
    Then Cart should still contain the product
    And Cart badge should display correct count

  Scenario: Integration - Product Availability Check
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    When User tries to add all available products to cart
    Then All products should be available for purchase
    And No "Out of Stock" messages should appear
    And Cart should contain all added products

  Scenario: Integration - Checkout Form Validation Integration
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    
    When User adds "Sauce Labs Backpack" to cart
    And User clicks cart icon
    And User clicks checkout button
    And User attempts checkout with missing first name
    Then First name validation should trigger
    And Continue button should be disabled
    And Error message should be shown
    
    When User enters first name as "John"
    Then First name field should be valid
    And Error message for first name should disappear
