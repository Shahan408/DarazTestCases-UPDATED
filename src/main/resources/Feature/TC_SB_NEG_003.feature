@TC03
Feature: Duplicate Words Input

  Scenario: User enters duplicate words in search
    Given User is on Daraz Main Page
    When User enters duplicate text in search bar
    And User clicks on Search button
    Then System should search for Single Keyword