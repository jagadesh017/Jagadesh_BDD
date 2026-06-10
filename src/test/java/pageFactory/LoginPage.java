package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.testng.Assert;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "input[type='email']")
    private WebElement emailAddress;

    @FindBy(css = "input[type='password']")
    private WebElement password;

    @FindBy(xpath = "//button[contains(text(), 'Login') or contains(text(), 'Sign In')]")
    private WebElement loginButton;

    public void enterUserNameAndPass(String emailID, String pass) {
        try {
            Thread.sleep(2000);
            wait.until(ExpectedConditions.visibilityOf(emailAddress));
            emailAddress.click();
            emailAddress.sendKeys(emailID);
            Thread.sleep(1000);
            wait.until(ExpectedConditions.visibilityOf(password));
            password.click();
            password.sendKeys(pass);
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("failed to enter username and password: " + e.getMessage());
        }
    }

    public void clickLoginButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            loginButton.click();
        } catch (Exception e) {
            System.out.println("Exception occurred while clicking login button: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("failed to click login button: " + e.getMessage());
        }

    }
}
