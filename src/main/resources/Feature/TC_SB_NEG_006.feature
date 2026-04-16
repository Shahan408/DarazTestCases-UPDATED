@TC13
Feature: Searching a product with HTML Tag
  Scenario: User searches for a product using HTML Tags
    Given User is on Daraz Main Page
    When User searches for a product with HTML Tags
    And User clicks search button
    Then The system should not render any HTML tags
