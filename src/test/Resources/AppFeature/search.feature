@All
Feature: Page Search

    @Smoke
    Scenario: search a Samsung Product in Amazon
    Given user is logged into the application
    When navigate to search bar and search for a product name "Samsung Ultra" and price 1500
    Then the results for the searched product "Iphone" is displayed

    @Sanity
    Scenario: search a Apple Product in Amazon
    Given user is logged into the application
    When navigate to search bar and search for a product name "Iphone" and price 1000
    Then the results for the searched product "Iphone" is displayed

    @Regression @Smoke
    Scenario: search a google Product in Amazon
    Given user is logged into the application
    When navigate to search bar and search for a product name "Pixel 10" and price 2000
    Then the results for the searched product "Iphone" is displayed