package pages;

import Base.TestBase;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends TestBase {
    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[@id=\"login-username\"]")
    public WebElement usernameField;

    @FindBy(xpath = "//*[@id=\"login-password\"]")
    public WebElement passwordField;

    @FindBy(xpath = "//*[@id=\"main-content\"]/div/div/div/div[2]/form/button")
    public WebElement loginButton;

    public void enterUsername(String username) {
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }
}