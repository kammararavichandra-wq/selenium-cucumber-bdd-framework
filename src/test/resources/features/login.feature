@regression
Feature: Login
  As a registered user
  I want to log in to SauceDemo
  So that I can shop for products

  Background:
    Given user is on the login page

  @smoke
  Scenario: Successful login with valid credentials
    When user logs in with username "standard_user" and password "secret_sauce"
    Then products page should be displayed

  Scenario Outline: Login fails with invalid credentials
    When user logs in with username "<username>" and password "<password>"
    Then login error message "<error>" should be displayed

    Examples:
      | username        | password     | error                                                                     |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |
      | invalid_user    | wrong_pass   | Epic sadface: Username and password do not match any user in this service |
      |                 | secret_sauce | Epic sadface: Username is required                                        |
      | standard_user   |              | Epic sadface: Password is required                                        |

  Scenario Outline: Login using test data from Excel
    When user logs in with row <row> of sheet "LoginData"
    Then the result should match the expected result in the sheet

    Examples:
      | row |
      | 1   |
      | 2   |
      | 3   |

  @smoke
  Scenario: User can log out
    Given user is logged in as "standard_user"
    When user logs out
    Then login page should be displayed
