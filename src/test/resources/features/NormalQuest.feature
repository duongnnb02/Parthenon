Feature: Normal Quest
  Scenario: Admin creates Normal Quest successfully
    Given admin has wallet connected
    And admin logins successfully
    When admin click Quests
    And admin choose tab Normal Quest
    And admin input all Normal Quest fields
    And admin click Create button
    Then admin see the normal quest created

  Scenario: User views Normal Quest successfully
    Given user has wallet connected
    And user logins successfully
    When user click Quests