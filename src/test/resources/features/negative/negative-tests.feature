Feature: Negative Test Cases - Invalid Scenarios

  Background:
    Given User navigates to SauceDemo website

  Scenario Outline: Login with invalid credentials
    When User enters username as "<username>"
    And User enters password as "<password>"
    And User clicks login button
    Then Error message should be displayed
    And Error message should contain "<expectedError>"
    
    Examples: Invalid Credentials
      | username           | password          | expectedError                   |
      | invalid_user       | secret_sauce      | Epic sadface                    |
      | standard_user      | wrong_password    | Epic sadface                    |
      | locked_out_user    | secret_sauce      | locked                          |
      |                    |                   | Epic sadface                    |
      | standard_user      |                   | Epic sadface                    |
      |                    | secret_sauce      | Epic sadface                    |

  Scenario Outline: SQL Injection attempts
    When User enters username as "<username>"
    And User enters password as "<password>"
    And User clicks login button
    Then Error message should be displayed
    And User should not be logged in
    
    Examples: SQL Injection Payloads
      | username                    | password  |
      | ' OR '1'='1                 | password  |
      | admin'--                    | anything  |
      | 1' UNION SELECT * --        | password  |
      | ' OR 1=1 --                 | password  |

  Scenario Outline: XSS attempts on login
    When User enters username as "<username>"
    And User enters password as "<password>"
    And User clicks login button
    Then Error message should be displayed
    And User should not be logged in
    
    Examples: XSS Payloads
      | username                            | password                              |
      | <script>alert('XSS')</script>      | password                              |
      | standard_user                       | <img src=x onerror='alert(1)'>       |
      | ';alert('XSS');//                  | password                              |
      | <svg onload=alert('XSS')>          | password                              |

  Scenario Outline: Invalid checkout information
    Given User is logged in with username "standard_user" and password "secret_sauce"
    When User adds "Sauce Labs Backpack" to cart
    And User clicks cart icon
    And User clicks checkout button
    And User enters first name as "<firstName>"
    And User enters last name as "<lastName>"
    And User enters postal code as "<postalCode>"
    And User clicks continue button
    Then Checkout should fail with error "<errorMessage>"
    
    Examples: Invalid Checkout Data
      | firstName | lastName | postalCode | errorMessage |
      |           | Doe      | 12345      | required     |
      | John      |          | 12345      | required     |
      | John      | Doe      |            | required     |
      |           |          |            | required     |
      | <script>  | Doe      | 12345      | invalid      |

  Scenario: Attempting to access checkout without login
    When User tries to access checkout page directly
    Then User should be redirected to login page

  Scenario: Attempting to access inventory without login
    When User tries to access inventory page directly
    Then User should be redirected to login page

  Scenario: Adding unavailable product to cart
    Given User is logged in with username "standard_user" and password "secret_sauce"
    When User attempts to add non-existent product to cart
    Then Error should be displayed

  Scenario: Negative quantity in cart
    Given User is logged in with username "standard_user" and password "secret_sauce"
    When User attempts to add negative quantity to cart
    Then Cart should not accept negative quantity

  Scenario: Special characters in first name
    Given User is logged in with username "standard_user" and password "secret_sauce"
    When User adds "Sauce Labs Backpack" to cart
    And User clicks cart icon
    And User clicks checkout button
    And User enters first name as "<script>alert('test')</script>"
    And User enters last name as "Doe"
    And User enters postal code as "12345"
    And User clicks continue button
    Then Either checkout succeeds or sanitizes input

  Scenario: Very long input in checkout fields
    Given User is logged in with username "standard_user" and password "secret_sauce"
    When User adds "Sauce Labs Backpack" to cart
    And User clicks cart icon
    And User clicks checkout button
    And User enters first name with 255 characters
    And User enters last name with 255 characters
    And User enters postal code with 255 characters
    And User clicks continue button
    Then Either checkout succeeds or truncates input

  Scenario: Session timeout handling
    Given User is logged in with username "standard_user" and password "secret_sauce"
    When Session timeout occurs
    Then User should be redirected to login page
    And Session data should be cleared
