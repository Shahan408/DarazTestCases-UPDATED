@TC04
Feature: Empty Search Validation

  Scenario: User performs empty search
    Given User is on Daraz Main Page
    When User clicks on Search button
    Then System should not search Anything