@TC05
Feature: Price Range Filter in Search on Daraz Home Page

Scenario: Search mobile phones under a specific price range
  Given User is on Daraz Main Page
  When User enters "mobile under 30000" in the search bar
  And User clicks on Search button
  Then The results should not include mobile phones above 30000
