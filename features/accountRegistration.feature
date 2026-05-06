Feature: Account Registration

  Scenario: Valid Account Registration
    Given user navigates to the Registration page
    When user enters the details into below fields
      | firstName | teleeele   |
      | lastName  | leeleeele  |
      | telephone | 6786833908 |
      | password  | test@123   |
    And user clicks on news letter
    And user clicks on privacy policy
    And user clicks on continue button
    Then the user account should get created successfully
