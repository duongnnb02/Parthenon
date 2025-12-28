Feature: Quest Line

  Scenario: Admin creates quest line successfully
    Given admin has wallet connected
    And admin logins successfully
    When admin clicks Quests
    And admin choose tab Quest Line
    And admin input all Quest Line fields
    And admin click Create button
    Then admin see the quest line "Devin Quest Line Title"

  Scenario: Admin updates questline successfully
    Given admin has wallet connected
    And admin logins successfully
    When admin clicks Quests
    And admin click Management Quests
    And admin choose tab Quest Lines
    And admin choose to edit created quest line
    And admin update all Quest Lines fields
    And admin click Update Quest button
    Then admin see the quest line "Devin Quest Line Title Updated"
