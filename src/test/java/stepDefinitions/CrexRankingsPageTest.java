package stepDefinitions;

import io.cucumber.java.en.*;
import org.testng.Reporter;
import pageFactory.CrexRankingPage;

public class CrexRankingsPageTest {
    public static CrexRankingPage page;

    @Given("I am on crex login page")
    public void i_am_on_crex_login_page() {
        Reporter.log("I am on crex login page",true);
        // initialize page object with the shared driver
        page = new CrexRankingPage(base.DriverInstance.driver);
    }
    @When("I click on rankings page link")
    public void i_click_on_rankings_page_link() {
        page.clickRankingsLink();
        Reporter.log("I click on rankings page link",true);
    }
    @Then("I should be redirected to the rankings page")
    public void i_should_be_redirected_to_the_rankings_page() {
        Reporter.log("I should be redirected to the rankings page",true);

    }
    @When("I click on womens rankings page link")
    public void i_click_on_womens_rankings_page_link() {
        page.clickWomenLink();
        Reporter.log("I click on women rankings page link",true);

    }
    @Then("I should be redirected to the womens rankings page")
    public void i_should_be_redirected_to_the_womens_rankings_page() {
        Reporter.log("I should be redirected to the women rankings page",true);

    }
    @When("I should see the womens rankings page")
    public void i_should_see_the_womens_rankings_page() throws InterruptedException {
        page.verifyRankingHeader();
        Reporter.log("header is displayed",true);

    }
    @Then("I should be redirected to the womens rankings")
    public void i_should_be_redirected_to_the_womens_rankings() {
        Reporter.log("I should be redirected to the womens rankings",true);
    }


}
