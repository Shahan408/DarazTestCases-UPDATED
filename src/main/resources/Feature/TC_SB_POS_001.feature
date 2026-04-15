@TC10
Feature: Search Box Test with Valid Product Name
  Scenario: Testing the Functionality by searching the Valid Product Name
    Given User is on Daraz Main Page
    When User searches for iPhone X
    And User clicks on Search button
    Then User should be able to see relevant products