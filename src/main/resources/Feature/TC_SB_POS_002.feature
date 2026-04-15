@TC01
Feature: Search Box Test with Brand Name
  Scenario: Testing the Functionality by searching the Valid Brand Name
    Given User is on Daraz Main Page
    When User searches for Samsung
    And User clicks on Search button
    Then User should be able to see different Samsung Mobiles