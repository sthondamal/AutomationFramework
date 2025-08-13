Feature: Solv Order details
  In order to check my order details
  As a Registered Seller
  I want to specify the features of order details page


  Background:
    Given a registered Seller Exists
    And seller is on Seller Portal Login page
    When seller enter the mobile number 8000000001
    And seller enters the otp 3510
    And seller clicks on Proceed button

    @Smoke
  Scenario: Check Retail or bulk order details
    Then Seller clicks on All Orders
    Then Seller checks the Retail or bulk order

    @Sanity
  Scenario: Check Delivered order details
    Then Seller clicks on All Orders
    Then Seller checks the Delivered order

  Scenario: Check Returned order details
    Then Seller clicks on All Orders
    Then Seller checks the Returned order

    @Sanity
  Scenario: Check FTL order details
    Then Seller clicks on All Orders
    Then Seller checks the FTL order