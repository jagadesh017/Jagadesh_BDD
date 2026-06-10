Feature: Login Functionality

Scenario: Test Login Functionality
  Given I am on the login page
  When I enter valid credentials
  Then I should be redirected to the dashboard