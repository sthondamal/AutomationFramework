Feature: Login Feature

  Scenario Outline: Login testing Combination
    Given a registered User Exists
    And User is on Seller Portal Login page
    When seller enter the User Name "<user_Name>" and "<Pwd>"
    Then seller clicks on Login button


    Examples:
    |user_Name|Pwd|
    |IncorrectUser   |password123|
    |Santhosh   |Incorrectpassword|
    |IncorrectUser   |Incorrectpassword|