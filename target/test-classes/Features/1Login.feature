@Product
Feature: Test login functionality

  Scenario Outline: Check login is successful with valid credentials
    Given User is on login page
    When User enters "<username>" and "<password>"
    And User clicks on login and navigated to the home page
    Then User clicks on leave button

    Examples: 
      | username | password |
      | Admin    | admin123 |

  