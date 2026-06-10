package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CrexRankingPage {
    private WebDriver driver;
    private org.openqa.selenium.support.ui.WebDriverWait wait;

    public CrexRankingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'rank')]")
    private WebElement rankingsLink;

    @FindBy(xpath = "//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'women')]")
    private WebElement womenLink;

    @FindBy(css = "div.ranking-head")
    private WebElement rankingHeader;

    public void clickRankingsLink() {
        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(rankingsLink));
            rankingsLink.click();
        } catch (Exception e) {
            // fallback: try a broader xpath
            try {
                org.openqa.selenium.WebElement el = driver.findElement(org.openqa.selenium.By.xpath("//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'rank')]") );
                el.click();
            } catch (Exception ex) {
                Assert.fail("Failed to click Rankings link: " + ex.getMessage());
            }
        }
    }

    public void clickWomenLink() {
        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(womenLink));
            womenLink.click();
        } catch (Exception e) {
            try {
                org.openqa.selenium.WebElement el = driver.findElement(org.openqa.selenium.By.xpath("//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'women')]") );
                el.click();
            } catch (Exception ex) {
                Assert.fail("Failed to click Women link: " + ex.getMessage());
            }
        }
    }

    public void verifyRankingHeader() throws InterruptedException {
        Thread.sleep(2000);
        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(rankingHeader));
            String rankingHeaderText = rankingHeader.getText();
            Assert.assertTrue(rankingHeaderText != null && rankingHeaderText.toLowerCase().contains("ranking"), "Ranking header text did not contain expected text");
        } catch (Exception e) {
            Assert.fail("Ranking header verification failed: " + e.getMessage());
        }
    }
}
