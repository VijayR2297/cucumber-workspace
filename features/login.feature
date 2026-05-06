Feature: login feature

  Scenario: login with valid credentials
    Given user navigates to the login page
    When user logging in with email "vjr098123@gmail.com" and password "Vijay@123"
    Then user should be successfully logged in
