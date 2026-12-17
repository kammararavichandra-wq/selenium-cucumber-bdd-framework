@regression
Feature: Checkout
  As a logged-in user
  I want to buy the products in my cart

  Background:
    Given user is logged in as "standard_user"
    And user adds "Sauce Labs Backpack" to the cart
    And user adds "Sauce Labs Bike Light" to the cart
    And user opens the cart

  @smoke
  Scenario: Place an order end to end
    Then cart should contain 2 items
    And cart should contain "Sauce Labs Backpack"
    When user proceeds to checkout
    And user enters first name "Ravi", last name "Kumar" and postal code "560037"
    And user finishes the order
    Then order confirmation "Thank you for your order!" should be displayed

  Scenario Outline: Checkout form validation
    When user proceeds to checkout
    And user enters first name "<firstName>", last name "<lastName>" and postal code "<postalCode>"
    Then checkout error message "<error>" should be displayed

    Examples:
      | firstName | lastName | postalCode | error                          |
      |           | Kumar    | 560037     | Error: First Name is required  |
      | Ravi      |          | 560037     | Error: Last Name is required   |
      | Ravi      | Kumar    |            | Error: Postal Code is required |
