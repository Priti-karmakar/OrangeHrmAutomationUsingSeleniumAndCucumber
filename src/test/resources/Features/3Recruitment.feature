@Product
Feature: Recruitment Page is automated

  Scenario Outline: Selecting options from dropdown
    Then User clicks on "<selectMenu>" and select "<option>" drop down on recruitment page

    Examples: 
      | selectMenu     | option         |
      | Job Title      | Java Developer |
      | Vacancy        | Senior QA Lead |
      | Hiring Manager | John Doe       |
      | Status         | Shortlisted    |

  Scenario Outline: Providing name of employee
    Then User enter "<empName>" in the input on recruitment page
    Then User enter "<commaWords>" in the comman input on recruitment page

    Examples: 
      | empName | commaWords |
      | Manu    | hi, hello  |

  Scenario Outline: User selects to and from dates
    Then User clicks on "<fieldName>" calendar and selects "<Date>" on recruitment page
    Then User clicks on "<fieldName1>" calendar and selects "<Date1>" on recruitment page
    Then User clicks on "<selectMenu>" and select "<option>" drop down
    Then User clicks on search button

    Examples: 
      | fieldName | Date       | fieldName1 | Date1      | selectMenu            | option |
      | From      | 2024-06-01 | To         | 2025-09-05 | Method of Application | Manual |
