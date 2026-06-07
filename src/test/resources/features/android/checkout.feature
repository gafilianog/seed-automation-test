@Regression @android
Feature: Buy product from My Demo App

  @Checkout
  Scenario Outline: User buys Sauce Lab Back Pack
    Given user is logged in to the app
    When user selects product "<product>"
    And user selects color "<color>"
    And user sets quantity to <quantity>
    And user adds product to cart
    And user proceeds to checkout
    And user fills shipping info with name "<fullName>" address1 "<address1>" address2 "<address2>" city "<city>" state "<state>" zip "<zip>" country "<country>"
    And user proceeds to payment
    And user fills payment info with name "<cardName>" card "<cardNumber>" expiry "<expiry>" cvv "<cvv>"
    And user proceeds to review
    Then review should show item "<product>"
    And review should show full name "<fullName>"
    And review should show address "<address1>"
    And review should show city "<city>" and state "<state>"
    And review should show card name "<cardName>"
    And review should show correct card number "<cardNumber>" and total amount from quantity <quantity>
    When user places the order
    Then order should be placed successfully

    Examples:
      | product              | color | quantity | fullName          | address1 | address2 | city   | state     | zip   | country | cardName          | cardNumber          | expiry  | cvv |
      | Sauce Labs Backpack  | Blue  | 2        | Hoshimachi Suisei | Comet    | Blue     | Star   | Milky Way | 12345 | Galaxy  | Hoshimachi Suisei | 4111 1111 1111 1111 | 12/25   | 123 |