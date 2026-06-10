package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class GooglePage {
    public WebDriver driver;
    private org.openqa.selenium.support.ui.WebDriverWait wait;

    public GooglePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // prefer stable locator; name='q' is common for Google search input
    @FindBy(name = "q")
    private WebElement searchBox;

    @FindBy(xpath = "//input[@aria-label='Google Search' or @aria-label='Search']")
    private List<WebElement> searchButton;


    public void enterSearchTerm(String searchTerm) throws InterruptedException {
        try {
            searchBox.click();
            searchBox.clear();
            searchBox.sendKeys(searchTerm);
            Thread.sleep(2000);
            searchBox.sendKeys(org.openqa.selenium.Keys.ENTER);
            Thread.sleep(1500);
        } catch (Exception e) {
            // fallback: try clicking the search button if present
            try {
                if (searchButton != null && searchButton.size() > 0) {
                    searchButton.get(0).click();
                }
                Thread.sleep(1000);
            } catch (Exception ex) {
                throw new RuntimeException("Failed to perform Google search: " + ex.getMessage(), ex);
            }
        }
    }

}