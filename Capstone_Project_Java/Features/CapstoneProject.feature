Feature: WordPress Navigation and Photo Search
@Test
  Scenario: Verify WordPress page title and Get WordPress navigation
    Given I launch the WordPress homepage
   # When I hover on Download & Extend and click Get WordPress
    Then I should see the heading "Get WordPress"
@Test
  Scenario: Verify Photo Directory search
    Given I navigate to Photo Directory
    When I search for "sunset"
    Then I should see image results