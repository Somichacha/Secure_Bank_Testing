package Step_definition;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.AccountsPage;

public class Accounts extends Base.TestBase {
    public AccountsPage accountsPage;


    @When("I navigate to the accounts page")
    public void iNavigateToTheAccountsPage() throws InterruptedException {
        Thread.sleep(5000);
        accountsPage = new AccountsPage();
        accountsPage.clickAccountsPage();
    }

        @Then("I should assert that checking and savings accounts are listed")
        public void iShouldAssertThatCheckingAndSavingsAccountsAreListed () {
            Assertions.assertEquals("Checking", accountsPage.getCheckingAccount());
            Assertions.assertEquals("Savings", accountsPage.getSavingsAccount());

        }

    @And("I should assert account name is visible")
    public void iShouldAssertAccountNameIsVisible() {
        Assertions.assertEquals("Everyday Checking", accountsPage.getEverydayChecking());
        Assertions.assertEquals("High-Yield Savings", accountsPage.getHighYieldSavings());

    }

    @Then("I should assert account number is masked")
    public void iShouldAssertAccountNumberIsMasked(){
        Assertions.assertEquals("****4321", accountsPage.getCheckingAccountNumber());
        Assertions.assertEquals("****8765", accountsPage.getSavingsAccountNumber());
    }

    @When("I login as overdraft_user with credentials")
    public void iLoginAsOverdraft_userWithCredentials() throws InterruptedException {
        Thread.sleep(5000);
        accountsPage = new AccountsPage();
        accountsPage.enterUsername("overdraft_user");
        accountsPage.enterPassword("bank_sauce");
        accountsPage.clickLogin();

    }

    @And("I navigate to accounts page")
    public void iNavigateToAccountsPage() throws InterruptedException {
        Thread.sleep(5000);
        accountsPage.clickAccountsPage();
    }

    @Then("I should assert overdraft warning indicator is present on the checking account")
    public void iShouldAssertOverdraftWarningIndicatorIsPresentOnTheCheckingAccount() throws InterruptedException {
        Thread.sleep(5000);
      Assertions.assertEquals("Overdrawn", accountsPage.getOverdraftWarningIndicator());
    }

    @When("I login as frozen_account_user with credentials")
    public void iLoginAsFrozen_account_userWithCredentials() throws InterruptedException {
        Thread.sleep(5000);
        accountsPage = new AccountsPage();
        accountsPage.enterUsername("frozen_user");
        accountsPage.enterPassword("bank_sauce");
        accountsPage.clickLogin();
    }

    @And("I move to accounts page")
    public void iMoveToAccountsPage() throws InterruptedException {
        Thread.sleep(5000);
        accountsPage.clickAccountsPage();
    }

    @Then("I should assert that account frozen banner is visible")
    public void iShouldAssertThatAccountFrozenBannerIsVisible() throws InterruptedException {
        Thread.sleep(5000);
        Assertions.assertEquals("Money movement actions are disabled while your account is frozen. Please contact support.", accountsPage.getAccountFrozenBanner());
    }

    @When("I login with such valid credentials")
    public void iLoginWithSuchValidCredentials() throws InterruptedException {
        Thread.sleep(5000);
        accountsPage = new AccountsPage();
        accountsPage.enterUsername("admin_user");
        accountsPage.enterPassword("admin_sauce");
        accountsPage.clickLogin();


    }

    @And("I go to the accounts page")
    public void iGoToTheAccountsPage() throws InterruptedException {
        Thread.sleep(5000);
        accountsPage.clickAccountsPage();
    }

    @Then("I should assert a copy icon is available next to the account number")
    public void iShouldAssertACopyIconIsAvailableNextToTheAccountNumber() {
            Assertions.assertTrue(accountsPage.isCopyIconDisplayed(), "Copy icon is missing next to the account number");
        }

    @When("I login with my valid credentials")
    public void iLoginWithMyValidCredentials() throws InterruptedException {
        Thread.sleep(5000);
        accountsPage = new AccountsPage();
        accountsPage.enterUsername("admin_user");
        accountsPage.enterPassword("admin_sauce");
        accountsPage.clickLogin();
    }

    @And("I am on the accounts page")
    public void iAmOnTheAccountsPage() throws InterruptedException {
        Thread.sleep(5000);
        accountsPage.clickAccountsPage();
    }

    @And("I click on Add Account")
    public void iClickOnAddAccount() throws InterruptedException {
        Thread.sleep(5000);
        accountsPage.clickAddAccount();
    }

    @And("I enter my name")
    public void iEnterMyName() {
      accountsPage.enterName("John Doe");
    }

    @And("I select 'Savings' from the account type dropdown")
    public void iSelectSavingsFromTheAccountTypeDropdown() throws InterruptedException {
        Thread.sleep(5000);
       accountsPage.selectAccountType("Savings");
    }

    @When("I enter the opening balance")
    public void iEnterTheOpeningBalance() throws InterruptedException {
        Thread.sleep(5000);
        accountsPage.enterOpeningBalance("1000");
    }

    @And("I accept the terms and conditions")
    public void iAcceptTheTermsAndConditions() throws InterruptedException {
        Thread.sleep(5000);
      accountsPage.clickCheckBox();
    }

    @And("I click Add account button")
    public void iClickAddAccountButton() throws InterruptedException {
        Thread.sleep(5000);
      accountsPage.clickAddAccountButton();
    }


    @Then("I should assert new account appears in the list")
    public void iShouldAssertNewAccountAppearsInTheList() {
        Assertions.assertTrue(accountsPage.isAccountDisplayed("John Doe"), "New Savings account was not found in the account list"
        );
    }
    }










