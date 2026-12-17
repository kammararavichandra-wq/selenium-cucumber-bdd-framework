@regression
Feature: Products
  As a logged-in user
  I want to sort products and add them to the cart

  Background:
    Given user is logged in as "standard_user"

  Scenario: Sort products by price low to high
    When user sorts products by "Price (low to high)"
    Then product prices should be in ascending order

  Scenario: Sort products by price high to low
    When user sorts products by "Price (high to low)"
    Then product prices should be in descending order

  Scenario: Sort products by name Z to A
    When user sorts products by "Name (Z to A)"
    Then product names should be in descending order

  @smoke
  Scenario: Add products to the cart updates the cart badge
    When user adds "Sauce Labs Backpack" to the cart
    And user adds "Sauce Labs Bike Light" to the cart
    Then cart badge should show 2

  Scenario: Remove a product from the products page
    When user adds "Sauce Labs Backpack" to the cart
    And user removes "Sauce Labs Backpack" from the products page
    Then cart badge should show 0
