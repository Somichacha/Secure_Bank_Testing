package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static Base.TestBase.driver;

public class TransferPage {

    public TransferPage() {
        PageFactory.initElements(driver, this);
    }

   // Declaring Locators

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/div/aside/div[1]/nav[1]/a[3]/span")
    public WebElement transferPage;

    @FindBy(xpath = "//*[@id=\"transfer-from-trigger\"]/span")
    public WebElement fromAccountDropdown;

    @FindBy(xpath = "//*[@id=\"_r_gp_\"]/div[2]/div")
    public WebElement toAccountDropdown;

    @FindBy(css = "[data-testid='transfer-amount-input']")
    public WebElement amountInputField;


    // Declaring Method


    public void clickTransferPage() {
       transferPage.click();
    }

    public void waitForTransferPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.urlContains("/bank/transfer"));
    }


    public boolean isFromAccountDropdownDisplayed() {
        return fromAccountDropdown.isDisplayed();
    }

    public boolean isToAccountDropdownDisplayed() {
        return toAccountDropdown.isDisplayed();
    }

    public boolean isAmountInputDisplayed() {
        return amountInputField.isDisplayed();
    }

    public void clickFromAccountDropdownTrigger(String name) {
        fromAccountDropdown.click();
    }

    public void clickToAccountDropdownTrigger(String AccountName) {
        toAccountDropdown.click();
    }


    public void enterAmount(String amount) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement input = wait.until(ExpectedConditions.visibilityOf(amountInputField));
        input.clear();
        input.sendKeys(amount);
    }


    }




