Feature: Facebook Login functionality


Scenario Outline: Login with valid and invalid credentials

    Given user opens the Chrome browser
    
    When user navigates to Facebook application
    
    And user enters "<EmailDatas>" in email field
    
    And user enters "<PasswordDatas>" in password field
    
    And user clicks on login button
    
    Then user should close the browser

  Examples:
    | EmailDatas              | PasswordDatas |
    | subashree0703@gmail.com | 23456         |
    | invalid@gmail.com       | wrongpass     |


