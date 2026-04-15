@TC07
Feature: Search product without spaces

  Scenario: Verify search functionality when product is entered without spaces
    Given User is on Daraz Main Page
    When User searches for a product without spaces
    And User clicks on Search button
    Then User should be able to see relevant search results with no space without affecting the output