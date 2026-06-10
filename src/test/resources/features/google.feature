Feature: Google Search

  Scenario Outline: Search for Selenium
    Given I am on google search page
    When I enter "Selenium" in the search field
    Then I should see search results for "Selenium"

    Examples:
      | searchTerm  |
      | Selenium    |
      | Cucumber    |
      | TestNG      |