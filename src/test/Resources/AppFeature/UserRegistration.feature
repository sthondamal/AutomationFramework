Feature: user Registration

  Scenario: user Registration
    Given User is on the registration page
    When user enters the following details
    |Santhosh|Thondamal|san@gmail.com|7777|Bangalore|
    |Darshan|Madappa|dan@gmail.com|6666|Bangalore|
    |Pankaj|Kumar|pangmail.com|5555|Mysore|
    Then User Registration completes

  Scenario: user Registration
    Given User is on the registration page
    When user enters the following details with different Maps
      |F Name|L Name|email|pwd|place|
      |Santhosh|Thondamal|san@gmail.com|7777|Bangalore|
      |Darshan|Madappa|dan@gmail.com|6666|Bangalore   |
      |Pankaj|Kumar|pangmail.com|5555|Mysore          |
    Then User Registration completes

