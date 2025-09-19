@Product
Feature: Leave Page is automated

  Scenario Outline: User selects to and from dates
    Then User clicks on "<fieldName>" calendar and selects "<Date>"
    Then User clicks on "<fieldName1>" calendar and selects "<Date1>"

    Examples: 
      | fieldName | Date       | fieldName1 | Date1      |
      | From Date | 2025-08-05 | To Date    | 2025-09-05 |

  Scenario Outline: Selecting options from dropdown
    Then User clicks on "<selectMenu>" and select "<option>" drop down

    Examples: 
      | selectMenu             | option         |
      | Show Leave with Status | Scheduled      |
      | Leave Type             | CAN - Personal |

  Scenario Outline: Providing name of employee
    Then User enter "<empName>" in the input
    Then User clicks on "<selectMenu>" and select "<option>" drop down
    And User clicks on checkBox
    Then User clicks on search button
		Then User clicks on recruitment button
    Examples: 
      | empName | selectMenu | option         |
      | Admin   | Sub Unit   | Administration |
