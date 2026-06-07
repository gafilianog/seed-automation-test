@Regression @android
Feature: Login to My Demo App

  @LoginSuccess
  Scenario: User log in successfully
    Given user is on the login screen
    When user enters username "bod@example.com" and password "10203040"
    Then user should be on the product list screen
