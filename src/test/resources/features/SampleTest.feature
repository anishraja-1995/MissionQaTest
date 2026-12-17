#@UI
#Feature: Sample Test

#  Scenario: Should see LIST USERS of all existing users
#    Given I get the default list of users from Page 1
#    When I get the list of all users within every page
#    Then I should see total users count equals the number of user ids


#  Scenario: Should see SINGLE USER data
#    Given I make a search for user 3
#    Then I should see the following user data
#      | first_name | email               |
#      | Emma       | emma.wong@reqres.in |

#  Scenario: Should see SINGLE USER NOT FOUND error code
#    Given I make a search for user 55
#    Then I receive error code 404 in response


#  Scenario: LOGIN - SUCCESSFUL by a user
#    Given I login unsuccessfully with the following data
#      | Email              | Password   |
#      | eve.holt@reqres.in | cityslicka |
#    Then I should get a response code of 200
#
#  Scenario: LOGIN - UNSUCCESSFUL by a user
#    Given I login with the following data
#      | Email              | Password |
#      | eve.holt@reqres.in |          |
#    Then I should get a response code of 400
#    And I should see the following response message:
#      | error | Missing password |

#  Scenario Outline: CREATE a user
#    Given I create a user with following "<Name>" "<Job>"
#    Then response should contain the following data
#      | name | job | id | createdAt |
#      |<Name>|<Job>|    |           |
#
#    Examples:
#      | Name  | Job     |
#      | Peter | Manager |
#      | Liza  | Sales   |

#  Scenario: Check item total cost and tax
#    Given User am on the home page
#    And User login in with the following details
#      | userName      | Password     |
#      | standard_user | secret_sauce |
#    And User add the following items to the basket
#      | Sauce Labs Backpack      |
#      | Sauce Labs Fleece Jacket |
#      | Sauce Labs Bolt T-Shirt  |
#      | Sauce Labs Onesie        |
#    And I should see 4 items added to the shopping cart
#    And I click on the shopping cart
#    And I verify that the QTY count for each item should be 1
#    And User remove the following item:
#      | Sauce Labs Fleece Jacket |
#    And User should see 3 items added to the shopping cart
#    And User click on the CHECKOUT button
#    And User type Checkout information as
#      |FirstName|LastName|ZipCode  |
#      |swagLabs1|swagLabs2|EC1A 9JU|
#    When User click on the CONTINUE button
#    Then Item total will be equal to the total of items on the list
#    And a Tax rate of 8.0 % is applied to the total
