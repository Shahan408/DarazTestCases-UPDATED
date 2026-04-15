@TC12
  Feature: Search with 1000+ Characters
    Scenario: User searches using very long input (1000+ characters)
      Given User is on Daraz Main Page
      When User enters a very long text in the search bar
      And User clicks search button
      Then The system should display an error message for long input


