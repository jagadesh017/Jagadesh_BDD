package stepDefinitions;

import base.DriverInstance;
import io.cucumber.java.en.*;
import org.testng.Reporter;
import pageFactory.LoginPage;

public class LoginPageTest {

    private LoginPage loginPage;

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        Reporter.log("I am on the login page");
        loginPage = new LoginPage(DriverInstance.driver);
    }

    @When("I enter valid credentials")
    public void i_enter_valid_credentials() {
        loginPage.enterUserNameAndPass("hello", "world");
        Reporter.log("I am logged in");
    }

    @Then("I should be redirected to the dashboard")
    public void i_should_be_redirected_to_the_dashboard() {
        loginPage.clickLoginButton();
        Reporter.log("I should be redirected to the dashboard");
    }

}
