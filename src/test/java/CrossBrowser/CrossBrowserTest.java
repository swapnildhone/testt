package CrossBrowser;


import org.testng.Assert;
import org.testng.annotations.Test;

public class CrossBrowserTest extends BaseTest {

    @Test
    public void verifyHomePage() {
        driver.get("https://example.com");

        Assert.assertEquals(
            driver.getTitle(),
            "Example Domain"
        );
    }

    @Test
    public void verifyUrl() {
        driver.get("https://example.com");

        Assert.assertTrue(
            driver.getCurrentUrl().contains("example.com")
        );
    }
}