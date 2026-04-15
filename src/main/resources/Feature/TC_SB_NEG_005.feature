@TC11
Feature: Search with URL
  Scenario: User searches with a URL
    Given User is on Daraz Main Page
    When User enters URL in search bar
    And User clicks on Search button
    Then System should not search Anything