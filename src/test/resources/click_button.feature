Feature: Click Button Test

  Scenario: Click Me should show correct message
    Given I open DemoQA Elements page
    When I go to Buttons page from Elements menu
    And I click the "Click Me" button
    Then I should see dynamic click message "You have done a dynamic click"
