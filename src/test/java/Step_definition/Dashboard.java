package Step_definition;


import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.openqa.selenium.WebElement;
import pages.*;


public class Dashboard extends Base.TestBase {
    private double calculatedTotal;
    private DashboardPage dashboardPage;
    private AccountsPage accountsPage;
    private LoginPage loginPage;
    private TransferPage transferpage;
    private BillPayPage billpaypage;
    private String initialHtmlClass;


    @Given("I enter application URL")
    public void iEnterApplicationURL() throws InterruptedException, IOException {
        initialize();
        dashboardPage = new DashboardPage();
        accountsPage = new AccountsPage();
        loginPage = new LoginPage();
        transferpage = new TransferPage();
        billpaypage = new BillPayPage();
        Thread.sleep(5000);
        driver.get(CONFIG.getProperty("URL"));

    }

    @When("I login with valid credentials")
    public void iLoginWithValidCredentials() throws InterruptedException {
        Thread.sleep(5000);
        loginPage.enterUsername("admin_user");
        loginPage.enterPassword("admin_sauce");
        loginPage.clickLogin();
    }

    @And("I navigate to dashboard")
    public void iNavigateToDashboard() throws InterruptedException {
        Thread.sleep(5000);
        dashboardPage.clickDashboard();
    }


    @Then("I should assert welcome message is visible")
    public void iShouldAssertWelcomeMessageIsVisible() throws InterruptedException {
        Thread.sleep(5000);
        String expected = "Welcome back, Admin";
        String actual = dashboardPage.getWelcomeMessage();
        Assertions.assertEquals(expected, actual);
    }

    @And("I Calculate sum of all checking and savings accounts")
    public void iCalculateSumOfAllCheckingAndSavingsAccounts() throws InterruptedException {
        Thread.sleep(5000);
        dashboardPage.clickAccounts();
        Thread.sleep(5000);
        String checkingText = accountsPage.getCheckingBalance();
        String savingsText = accountsPage.getSavingsBalance();
        double checkingBalance = Double.parseDouble(checkingText.replace("$", "").replace(",", "").trim());
        double savingsBalance = Double.parseDouble(savingsText.replace("$", "").replace(",", "").trim());
        calculatedTotal = checkingBalance + savingsBalance;
        Thread.sleep(5000);
        dashboardPage.clickDashboard();
    }


    @Then("I should assert total balance displays the correct sum")
    public void iShouldAssertTotalBalanceDisplaysTheCorrectSum() throws InterruptedException {
        Thread.sleep(5000);
        String totalText = dashboardPage.getTotalBalance();
        double displayedTotal = Double.parseDouble(totalText.replace("$", "").replace(",", "").trim());
        Assertions.assertEquals(calculatedTotal, displayedTotal, 0.01);
    }

    @When("I locate the Recent transactions widget")
    public void iLocateTheRecentTransactionsWidget() throws InterruptedException {
        Thread.sleep(5000);
        dashboardPage.getRecentTransactions();
    }

    @And("I assert that maximum {int} transactions are shown")
    public void iAssertThatMaximumTransactionsAreShown(int maximum) {
        int transactionCount = dashboardPage.getTransactionRows().size();
        Assertions.assertTrue(transactionCount <= maximum, "Expected maximum of " + maximum + " transactions, but found " + transactionCount);
    }

    @Then("I should assert transactions are sorted by date descending")
    public void iShouldAssertTransactionsAreSortedByDateDescending() {
        List<WebElement> dateElements = dashboardPage.getTransactionDates();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        for (int i = 0; i < dateElements.size() - 1; i++) {
            String currentDate = dateElements.get(i).getText();
            String nextDate = dateElements.get(i + 1).getText();
            LocalDate current = LocalDate.parse(currentDate, formatter);
            LocalDate next = LocalDate.parse(nextDate, formatter);
            Assertions.assertTrue(!current.isBefore(next), "Transactions are not sorted by date descending");
        }

    }

    @When("I click the Transfer quick action button")
    public void iClickTheTransferQuickActionButton() throws InterruptedException {
        Thread.sleep(5000);
        transferpage.clickTransferPage();
    }

    @Then("I should assert URL changes to {string}")
    public void iShouldAssertURLChangesTo(String expectedURL) {
        transferpage.waitForTransferPage();
        String actualURL = driver.getCurrentUrl();
        Assertions.assertTrue(actualURL.contains(expectedURL), "Expected URL to contain: " + expectedURL + " but found: " + actualURL);
    }

    @When("I click the Pay Bills quick action button")
    public void iClickThePayBillsQuickActionButton() throws InterruptedException {
        Thread.sleep(5000);
        billpaypage.clickBillPayPage();
    }

    @Then("I should assert the URL changes to {string}")
    public void iShouldAssertTheURLChangesTo(String expectedURL) {
        billpaypage.waitForBillPayPage();
        String actualURL = driver.getCurrentUrl();
        Assertions.assertTrue(actualURL.contains(expectedURL), "Expected URL to contain: " + expectedURL + " but found: " + actualURL);
    }

    @When("I click the theme toggle icon in the top navigation bar")
    public void iClickTheThemeToggleIconInTheTopNavigationBar() throws InterruptedException {
        Thread.sleep(5000);
        initialHtmlClass = dashboardPage.htmlTag.getAttribute("class");
        dashboardPage.clickThemeToggle();
    }

    @Then("I should assert that the {string} class is added or removed from the HTML tag")
    public void iShouldAssertThatTheDarkClassIsAddedOrRemovedFromTheHTMLTag(String darkClass) {
        String finalHtmlClass = dashboardPage.htmlTag.getAttribute("class");
        boolean wasDark = initialHtmlClass.contains(darkClass);
        boolean isDark = finalHtmlClass.contains(darkClass);
        Assertions.assertNotEquals(wasDark, isDark, "The '" + darkClass + "' class was not added or removed.");
    }
    }








