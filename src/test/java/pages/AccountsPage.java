package pages;

import Base.TestBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountsPage extends TestBase {
    public AccountsPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/div/aside/div[1]/nav[1]/a[2]/span")
    public WebElement accountsPage;
    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[2]/table/tbody/tr[1]/td[3]")
    public WebElement checkingBalance;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[2]/table/tbody/tr[2]/td[3]")
    public WebElement savingsBalance;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[2]/table/tbody/tr[1]/td[2]/span")
    public WebElement checkingAccount;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[2]/table/tbody/tr[2]/td[2]/span")
    public WebElement savingsAccount;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[2]/table/tbody/tr[1]/td[1]/p[1]")
    public WebElement everydayChecking;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[2]/table/tbody/tr[2]/td[1]/p[1]")
    public WebElement highYieldSavings;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[2]/table/tbody/tr[1]/td[1]/p[2]")
    public WebElement checkingAccountNumber;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[2]/table/tbody/tr[2]/td[1]/p[2]")
    public WebElement savingsAccountNumber;
    @FindBy(xpath = "//*[@id=\"login-username\"]")
    public WebElement usernameField;

    @FindBy(xpath = "//*[@id=\"login-password\"]")
    public WebElement passwordField;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/div/div[2]/form/button")
    public WebElement loginButton;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[2]/table/tbody/tr[1]/td[4]/span")
    public WebElement overDrawn;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div[1]/span[2]")
    public WebElement accountFrozen;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[1]/button")
    public WebElement addAccount;

    @FindBy(xpath = "//*[@id=\"account-form-name\"]")
    public WebElement nameField;

    @FindBy(xpath = "//*[@id=\"account-form-type-trigger\"]/span")
    public WebElement accountTypeDropdown;

    @FindBy(xpath = "//div[normalize-space()='Savings']")
    public WebElement savingsOption;

    @FindBy(name = "account_balance_field")
    public WebElement openingBalanceField;
    @FindBy(css = "[data-testid='account-form-accept-terms-checkbox']")
    public WebElement checkBox;

    @FindBy(css = "[data-testid='save-account-form-btn'")
    public WebElement addAccountButton;

    // Declaring Methods
    public String getCheckingBalance() {
        return checkingBalance.getText();
    }

    public String getSavingsBalance() {
        return savingsBalance.getText();
    }

    public void clickAccountsPage() {
        accountsPage.click();
    }

    public String getCheckingAccount() {
        return checkingAccount.getText();

    }

    public String getSavingsAccount() {
        return savingsAccount.getText();
    }

    public String getEverydayChecking() {
        return everydayChecking.getText();
    }

    public String getHighYieldSavings() {
        return highYieldSavings.getText();
    }

    public String getCheckingAccountNumber() {
        return checkingAccountNumber.getText();
    }

    public String getSavingsAccountNumber() {
        return savingsAccountNumber.getText();
    }

    public void enterUsername(String username) {
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();

    }

    public String getOverdraftWarningIndicator() {
        return overDrawn.getText();
    }

    public String getAccountFrozenBanner() {
        return accountFrozen.getText();
    }

    public boolean isCopyIconDisplayed() {
        return !driver.findElements(By.xpath("//*[contains(@class,'copy')]")).isEmpty();
    }

    public void clickAddAccount() {
        addAccount.click();
    }

    public void enterName(String name) {
        nameField.sendKeys(name);
    }

    public void selectAccountType(String accountType) {
        accountTypeDropdown.click();
        savingsOption.click();
    }

    public void enterOpeningBalance(String amount) {
       openingBalanceField.clear();
        openingBalanceField.sendKeys(amount);
    }

    public void clickCheckBox() {
        checkBox.click();
    }

    public void clickAddAccountButton() {
        addAccountButton.click();
    }

    public boolean isAccountDisplayed(String accountName) {
        return !driver.findElements(
                By.xpath("//*[normalize-space()='" + accountName + "']")
        ).isEmpty();
    }
}


