Feature: Dashboard Functionality

  Background:
    Given I enter application URL
    When I login with valid credentials
    And I navigate to dashboard

  Scenario: Verify dashboard load
    Then I should assert welcome message is visible

  Scenario:Verify total balance display
    And I Calculate sum of all checking and savings accounts
    Then I should assert total balance displays the correct sum

  Scenario: Verify Recent Transactions Widget
    When I locate the Recent transactions widget
    And I assert that maximum 5 transactions are shown
    Then I should assert transactions are sorted by date descending

  Scenario: Verify Quick Transfer Link
    When I click the Transfer quick action button
    Then I should assert URL changes to "/bank/transfer"

  Scenario: Verify Quick Pay Bill Link
    When I click the Pay Bills quick action button
    Then I should assert the URL changes to "/bank/bill-pay"

  Scenario: Verify Theme Toggle
    When I click the theme toggle icon in the top navigation bar
    Then I should assert that the 'dark' class is added or removed from the HTML tag


