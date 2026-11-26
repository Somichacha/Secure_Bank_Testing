package Step_definition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.TransferPage;

public class Transfer extends Base.TestBase {
    public TransferPage transferPage;

    @And("I navigate to the transfer page")
    public void iNavigateToTheTransferPage() {
        transferPage = new TransferPage();
        transferPage.clickTransferPage();
    }

    @When("I assert From account and To account dropdowns are present")
    public void iAssertFromAccountAndToAccountDropdownsArePresent() {
        Assertions.assertTrue(transferPage.isFromAccountDropdownDisplayed());
        Assertions.assertTrue(transferPage.isToAccountDropdownDisplayed());
    }

    @Then("I should assert that the amount input field is present")
    public void iShouldAssertThatTheAmountInputFieldIsPresent() {
        Assertions.assertTrue(transferPage.isAmountInputDisplayed());
    }

    @When("I select same account for From and To")
    public void iSelectSameAccountForFromAndTo() throws InterruptedException {
        Thread.sleep(5000);
        transferPage.clickFromAccountDropdownTrigger("Everyday Checking");
        Thread.sleep(5000);
        transferPage.clickToAccountDropdownTrigger("High-Yield Savings");
    }

    @And("I enter a valid amount")
    public void iEnterAValidAmount() {
        transferPage.enterAmount("1000");
    }

    @And("I click review transfer button")
    public void iClickReviewTransferButton() {

    }

    @Then("I should assert error {string} is displayed")
    public void iShouldAssertErrorFromAndToAccountsMustBeDifferentIsDisplayed(String expectedError) {

    }

    @When("I select valid From and To accounts")
    public void iSelectValidFromAndToAccounts() throws InterruptedException {
        Thread.sleep(5000);
        transferPage.clickFromAccountDropdownTrigger("Everyday Checking — $4,250.00");
        transferPage.clickToAccountDropdownTrigger("High-Yield Savings — $12,800.00");
    }

    @And("I enter an amount greater than From account")
    public void iEnterAnAmountGreaterThanFromAccount() throws InterruptedException {
        Thread.sleep(5000);
        transferPage.enterAmount("7000");
    }

    @And("I click review transfer")
    public void iClickReviewTransfer() {
    }

    @Then("I should assert error {string} error is displayed")
    public void iShouldAssertErrorIsDisplayed(String expectedError) {


    }
}
