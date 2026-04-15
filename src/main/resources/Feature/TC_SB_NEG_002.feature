@TC08
Feature: Search with Only Spaces

  Scenario: User performs search with only spaces
    Given User is at Daraz Main Page
    When User enters only spaces in search bar
    And User clicks on Search button
    Then System should not search Anything