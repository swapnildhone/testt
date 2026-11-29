package TestNG_Listner;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {
    	
    	SoftAssert softAssert = new SoftAssert();
        setup();

        driver.get("https://example.com");
//        softAssert.assertEquals(driver.getTitle(), "Amazon");

        Assert.assertEquals(driver.getTitle(), "Wrong Title");
    }

}
