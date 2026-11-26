package pages;

import Base.TestBase;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class DashboardPage extends TestBase {
    public DashboardPage() {
        PageFactory.initElements(driver, this);
    }

    // Declaring locators
    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[1]/h1")
    public WebElement welcomeMessage;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/div/aside/div[1]/nav[1]/a[2]")
    public WebElement accountsLink;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/div/aside/div[1]/nav[1]/a[1]")
    public WebElement dashboardLink;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/div[2]/div[1]/p[1]")
    public WebElement totalBalance;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/section/div[1]/h2")
    public WebElement recentTransactions;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/section/div[2]/table/tbody/tr")
    public List<WebElement> transactionRows;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/main/div/section/div[2]/table/tbody/tr/td[1]")
    public List<WebElement> transactionDates;

    @FindBy(tagName = "html")
    public WebElement htmlTag;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/header/div/button[1]")
    public WebElement themeToggle;

    // Declaring method
    public String getWelcomeMessage() {
        return welcomeMessage.getText();
    }

    public void clickAccounts() {
        accountsLink.click();
    }

    public void clickDashboard() {
        dashboardLink.click();
    }

    public String getTotalBalance() {
        return totalBalance.getText();
    }

    public void getRecentTransactions() {
        recentTransactions.getText();
    }

    public List<WebElement> getTransactionRows() {
        return transactionRows;
    }

    public List<WebElement> getTransactionDates() {
        return transactionDates;
    }

    public void clickThemeToggle () {
        themeToggle.click();
    }


}