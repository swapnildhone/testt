package CrossBrowser;


import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;



public class BaseTest {
	
	protected WebDriver driver;

	@BeforeMethod
	@Parameters("browser")
	public void setUp(String browser) {
		switch (browser.toLowerCase()) {
		case "chrome" : {
			
			ChromeOptions options = new ChromeOptions();
			driver = new ChromeDriver(options);
		}

		case "edge" : {
			EdgeOptions options = new EdgeOptions();
			driver = new EdgeDriver(options);
		}

		case "firefox" : {
			FirefoxOptions options = new FirefoxOptions();
			driver = new FirefoxDriver(options);
		}

		/*
		 * default throw new IllegalArgumentException( "Unsupported browser: " + browser
		 * );
		 */
		}

		driver.manage().timeouts()
		.implicitlyWait(Duration.ofSeconds(10));

		driver.manage().window().maximize();
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
