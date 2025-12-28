Feature: Login

  Scenario: Login Parthenon successfully
    When user has wallet connected
    Then user logins successfully

  Scenario: Login Admin successfully
    When admin has wallet connected
    Then admin logins successfully
