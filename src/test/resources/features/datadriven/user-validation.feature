Feature: Data-Driven User Validation Tests

  Background:
    Given User navigates to SauceDemo website

  Scenario Outline: Validate login with multiple user credentials
    When User enters username as "<username>"
    And User enters password as "<password>"
    And User clicks login button
    Then Login result should be "<result>"
    
    Examples: Valid Users
      | username                    | password      | result  | description                      |
      | standard_user               | secret_sauce  | SUCCESS | Standard user                    |
      | problem_user                | secret_sauce  | SUCCESS | Problem user with UI glitches    |
      | performance_glitch_user     | secret_sauce  | SUCCESS | User with slow loading           |

  Scenario Outline: Validate checkout information
    Given User is logged in with username "<username>" and password "<password>"
    When User adds "Sauce Labs Backpack" to cart
    And User clicks cart icon
    And User clicks checkout button
    And User enters first name as "<firstName>"
    And User enters last name as "<lastName>"
    And User enters postal code as "<postalCode>"
    And User clicks continue button
    Then Checkout result should be "<result>"
    
    Examples: Valid Checkout Data
      | username      | password      | firstName | lastName | postalCode | result  |
      | standard_user | secret_sauce  | John      | Doe      | 12345      | SUCCESS |
      | standard_user | secret_sauce  | Jane      | Smith    | 54321      | SUCCESS |
      | standard_user | secret_sauce  | Robert    | Johnson  | 00000      | SUCCESS |

  Scenario Outline: Validate product prices
    Given User is logged in with username "standard_user" and password "secret_sauce"
    When User is on inventory page
    Then Product "<productName>" should have price "$<expectedPrice>"
    
    Examples: Product Prices
      | productName                         | expectedPrice |
      | Sauce Labs Backpack                 | 29.99          |
      | Sauce Labs Bike Light               | 9.99           |
      | Sauce Labs Bolt T-Shirt             | 15.99          |
      | Sauce Labs Fleece Jacket            | 49.99          |
      | Sauce Labs Onesie                   | 7.99           |
      | Test.allTheThings() T-Shirt (Red)   | 15.99          |

  Scenario Outline: Validate cart total calculation
    Given User is logged in with username "standard_user" and password "secret_sauce"
    When User adds "<product1>" to cart
    And User adds "<product2>" to cart
    And User adds "<product3>" to cart
    And User clicks cart icon
    Then Cart total should be approximately "$<expectedTotal>"
    
    Examples: Multiple Products
      | product1                | product2              | product3                     | expectedTotal |
      | Sauce Labs Backpack     | Sauce Labs Bike Light | Sauce Labs Bolt T-Shirt      | 55.97          |
      | Sauce Labs Onesie       | Sauce Labs Bike Light | Test.allTheThings() T-Shirt  | 33.97          |
      | Sauce Labs Fleece Jacket| Sauce Labs Backpack   | Sauce Labs Onesie            | 87.97          |
