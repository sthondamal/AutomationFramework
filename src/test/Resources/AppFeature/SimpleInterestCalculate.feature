Feature: Simple Interest calculation with final amount to be paid

  Scenario Outline: Calculate Simple Interest and Final Amount
    Given I have principal amount <principal>
    And the rate of interest is <rate> percent
    And the time period is <time> years
    When I calculate the simple interest
    Then the simple interest should be <interest>
    And the final amount to be paid should be <finalAmount>

    Examples:
      | principal | rate | time | interest | finalAmount |
      | 1000      | 5.5   | 2    | 110      | 1110       |
      | 2000      | 7.5    | 3    | 650      | 2450        |
      | 1500      | 4.2    | 5    | 300      | 1815       |