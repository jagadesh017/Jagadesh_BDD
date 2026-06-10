Feature: Test Login Functionality
  @smoke
  Scenario: Test Login Functionality
    Given I am on the login page
    When I enter valid credentials
    Then I should be redirected to the dashboard


    @regression
    Scenario: Test Crex Rankings
        Given I am on crex login page
        When I click on rankings page link
        Then I should be redirected to the rankings page
        When I click on womens rankings page link
        Then I should be redirected to the womens rankings page
        When I should see the womens rankings page
        Then I should be redirected to the womens rankings

      @jaga
      Scenario Outline: Test Search field for google
        Given I am on google search page
        When I enter <searchTerm> in the search field
        Then I should see search results for <searchTerm>

        Examples:
          | searchTerm  |
          | Selenium    |
          | Cucumber    |
          | TestNG      |