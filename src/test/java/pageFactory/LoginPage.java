package pageFactory;

import org.apache.poi.ss.formula.functions.T;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {
    public static WebDriver driver;
    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "#_R_1h6kqsqppb6amH1_")
    private WebElement emailAddress;

    @FindBy(css = "#_R_1hmkqsqppb6amH1_")
    private WebElement password;

    @FindBy(xpath = "//*[@role='button']")
    private WebElement loginButton;

    public LoginPage enterUserNameAndPass(String emailID, String pass) {
        try {
            Thread.sleep(2000);
            emailAddress.click();
            emailAddress.sendKeys(emailID);
            Thread.sleep(2000);
            password.sendKeys(pass);
            Thread.sleep(2000);
        } catch (Exception e) {
            Assert.fail("failed to enter username and password");
        }
        return this;
    }
    public LoginPage clickLoginButton() {
        try {
            loginButton.click();
        } catch (Exception e) {
            Assert.fail("failed to click login button");
        }
        return this;

    }
}
