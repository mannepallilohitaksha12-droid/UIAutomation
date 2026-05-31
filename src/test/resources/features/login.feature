Feature: SauceDemo Login Tests

  Background:
    Given User navigates to SauceDemo website

  Scenario: Successful login with valid credentials
    When User enters username as "standard_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    Then User should be logged in successfully
    And Inventory page should be displayed

  Scenario: Login with invalid username
    When User enters username as "invalid_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    Then Error message should be displayed

  Scenario: Login with invalid password
    When User enters username as "standard_user"
    And User enters password as "invalid_password"
    And User clicks login button
    Then Error message should be displayed

  Scenario: Login with locked out user
    When User enters username as "locked_out_user"
    And User enters password as "secret_sauce"
    And User clicks login button
    Then Error message should be displayed
    And Error message should contain "locked"
