@TC10
Feature: Search with Special Characters
  Scenario: User Performs search with Special Characters
    Given User is at Daraz Main Page
    When User enters Special Characters in search bar
    And User clicks on Search button
    Then System should not search Anything