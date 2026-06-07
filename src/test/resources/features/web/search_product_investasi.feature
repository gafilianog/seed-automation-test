@Regression @web
Feature: Search Product Investasi in Explore

  @SearchInvestProduct
  Scenario Outline: User searches for a product in Explore
    Given user is logged in to Bibit web
    When user navigates to Explore page
    And user searches for "<product>"
    Then search results for "<product>" should be displayed
    And user can open product "<product>" detail page
    Then user back to home page
    Examples:
      | product |
      | BBCA    |
      | FR0076  |