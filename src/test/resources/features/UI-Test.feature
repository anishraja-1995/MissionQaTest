
@UI
Feature: Checkout items in the basket
#  Please use home page of https://www.saucedemo.com/

  Scenario: Check item total cost and tax
    Given User am on the home page
    And User login in with the following details
      | userName      | Password     |
      | standard_user | secret_sauce |
    And User add the following items to the basket
      | Sauce Labs Backpack      |
      | Sauce Labs Fleece Jacket |
      | Sauce Labs Bolt T-Shirt  |
      | Sauce Labs Onesie        |
    And I should see 4 items added to the shopping cart
    And I click on the shopping cart
    And I verify that the QTY count for each item should be 1
    And User remove the following item:
      | Sauce Labs Fleece Jacket |
    And User should see 3 items added to the shopping cart
    And User click on the CHECKOUT button
    And User type Checkout information as
    |FirstName|LastName|ZipCode  |
    |swagLabs1|swagLabs2|EC1A 9JU|
    When User click on the CONTINUE button
    Then Item total will be equal to the total of items on the list
    And a Tax rate of 8 % is applied to the total


