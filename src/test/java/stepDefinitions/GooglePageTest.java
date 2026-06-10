package stepDefinitions;

import base.DriverInstance;
import io.cucumber.java.en.*;
import org.testng.Reporter;
import pageFactory.GooglePage;

public class GooglePageTest {
    GooglePage googlePage ;
    @Given("I am on google search page")
    public void i_am_on_google_search_page() {
        Reporter.log("launched google search page");
        googlePage = new GooglePage(DriverInstance.driver);
    }
    @When("I enter {string} in the search field")
    public void i_enter_selenium_in_the_search_field(String searchTerm) throws InterruptedException {
        googlePage.enterSearchTerm(searchTerm);
        Reporter.log("entering Selenium in the search field");

    }
    @Then("I should see search results for {string}")
    public void i_should_see_search_results_for(String searchTerm) {
        Reporter.log("search results for Selenium are displayed");

    }
}
