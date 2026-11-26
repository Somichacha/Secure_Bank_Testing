Feature: Account functionality

  Background:
    Given I enter application URL

   #And I navigate to dashboard
    #And I navigate to the accounts page



  Scenario: Verify account lists load
    When I login with valid credentials
    And I navigate to dashboard
    When I navigate to the accounts page
    Then I should assert that checking and savings accounts are listed

  Scenario: Verify Account Details Display
    When I login with valid credentials
    And I navigate to dashboard
    And I navigate to the accounts page
    And I should assert account name is visible
    Then I should assert account number is masked

  Scenario: Verify Overdraft Banner
    When I login as overdraft_user with credentials
    And I navigate to dashboard
    And I navigate to accounts page
    Then I should assert overdraft warning indicator is present on the checking account

  Scenario: Verify Frozen Account Alert
    When I login as frozen_account_user with credentials
    And I move to accounts page
      Then I should assert that account frozen banner is visible

  Scenario: Verify Copy Account Number
        When I login with such valid credentials
        And I go to the accounts page
        Then I should assert a copy icon is available next to the account number

  Scenario: Verify Add Account Functionality
    When I login with my valid credentials
    And I am on the accounts page
    And I click on Add Account
    And I enter my name
    And I select 'Savings' from the account type dropdown
    When I enter the opening balance
    And I accept the terms and conditions
    And I click Add account button
    Then I should assert new account appears in the list
