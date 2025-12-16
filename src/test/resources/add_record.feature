Feature: WebTables Add & Edit Record

  Scenario: Add a record then edit it and verify changes
    Given I open DemoQA WebTables page
    When I add a new record with firstName "Deniz" lastName "Yazici" email "deniz.yazici@test.com" age "35" salary "10000" department "QA"
    And I edit the record with email "deniz.yazici@test.com" and set department to "Automation QA"
    Then the record with email "deniz.yazici@test.com" should have department "Automation QA"
