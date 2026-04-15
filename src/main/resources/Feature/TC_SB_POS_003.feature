@TC02
Feature: Search Box Test with Case Insensitive Search

  Scenario: Testing case insensitive search
    Given User is on Daraz Main Page
    When User searches for MOBILE
    And User goes back to homepage
    When User searches for mobile
    Then User should be able to see different Mobiles