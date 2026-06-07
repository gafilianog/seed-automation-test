@Regression @android
Feature: Sort products in My Demo App

  @Sort
  Scenario Outline: User sorts products by "<sortOption>"
    Given user is logged in to the app
    When user opens sort options
    And user selects sort by "<sortOption>"
    Then products should be sorted by "<sortOption>"

    Examples:
      | sortOption         |
      | Name - Descending  |
      | Price - Ascending  |