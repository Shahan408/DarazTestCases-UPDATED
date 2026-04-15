@TC06
Feature: Searching a product with Extra Spaces
  Scenario: Testing search functionality with leading and trailing spaces
    Given User is on Daraz Main Page
    When User searches with any product with extra spaces
    Then User should be able to see relevant search results with extra spaces without affecting the output

