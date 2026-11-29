package TestNG_Listner;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class TestListener implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {
		DateTimeFormatter formatter =
				DateTimeFormatter.ofPattern("HH_mm_ss");
		String currentTime = LocalTime.now().format(formatter);

		System.out.println("Test Failed: " + result.getName());
		// Get WebDriver from your test class
		Object testClass = result.getInstance();
		WebDriver driver =   ((BaseTest) testClass).getDriver();
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		File destination = new File("./screenshots/" + result.getName()+""+currentTime + ".png");
		try {
			Files.createDirectories(destination.getParentFile().toPath());
			Files.copy(
					source.toPath(),
					destination.toPath(),
					StandardCopyOption.REPLACE_EXISTING
					);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Screenshot saved: " + destination.getAbsolutePath());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
