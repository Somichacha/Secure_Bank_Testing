package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static Base.TestBase.driver;


public class BillPayPage {
    public BillPayPage() {
        PageFactory.initElements(driver, this);
    }

    // Declaring Locators
    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/div/aside/div[1]/nav[1]/a[5]/span")
    public WebElement billPayPage;

    // Declaring Methods
    public void clickBillPayPage() {
        billPayPage.click();
    }
    public void waitForBillPayPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/bank/bill-pay"));
    }
}
