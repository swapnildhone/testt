package TestRunner;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class testRunner {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();

		driver.switchTo().newWindow(WindowType.TAB);
		driver.switchTo().newWindow(WindowType.TAB);
		driver.switchTo().newWindow(WindowType.TAB);
		Set<String> windows = driver.getWindowHandles();
		String mwin = null;
		for(String win:windows) {
			System.out.println((win));
			driver.switchTo().window(win);	
			if(!driver.getTitle().equals(("Instagram"))){
				driver.close();
//				break;
			}else {
				mwin=win;
			}
		}	
		
		System.out.println("main Win = "+mwin);
		WebElement scen=driver.findElement(By.xpath("//*[@aria-label='Instagram']"));
		 
		 File ele = scen.getScreenshotAs(OutputType.FILE);
		 File destination = new File("screenshots/login.png");
//		 FileHandler.copy(ele, "C:\\Users\\hp\\eclipse-workspace\\API_Automation\\screenshots\\cscs.png");
		 
		 FileHandler.copy(ele,destination);
		driver.switchTo().window(mwin);
		
		
	}
	
	
	

}
