Feature: Transfer functionality

  Background:
    Given I enter application URL
    When I login with valid credentials
    And I navigate to dashboard
    And I navigate to the transfer page

  Scenario: Verify Internal Transfer Form Load
      When I assert From account and To account dropdowns are present
      Then I should assert that the amount input field is present

  Scenario: Verify Same Account Validation
    When I select same account for From and To
    And I enter a valid amount
    And I click review transfer button
    Then I should assert error 'From and To accounts must be different' is displayed

    Scenario: Verify Insufficient Funds Validation
      When I select valid From and To accounts
        And I enter an amount greater than From account
        And I click review transfer
        Then I should assert error 'Insufficient funds' error is displayed