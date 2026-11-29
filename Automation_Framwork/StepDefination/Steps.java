package StepDefination;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import PageObject.LoginPage;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Steps {
	public WebDriver driver;
	public LoginPage lp;

	@Given("user Launch Chrome Browser")
	public void UserLaunchBrows() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		lp=new LoginPage(driver);

	}
	@When("User opens url")
	public void UserOpenUrl(String url) {
		driver.get(url);
	}
	@When("User enters Email as")
	public void UserEnterPwd(String email,String pwd) {
		lp.setUSername(email);
		lp.setPassword(pwd);
	}
	@When("Click on login")
	public void UserLogin() {
		lp.setLoginButton();
	}
	@Then("PAge title sould be string{String}")
	public void PagetitleString(String title) {
		if(driver.getPageSource().contains("Login was unsucessful.")) {
			driver.close();
		}else {
			System.out.println("Log in Sucess");
		}
	}
	@When("User Click on Log out link")
	public void UserLogout() throws InterruptedException {
		lp.setLogout();
		Thread.sleep(2000);
	}

	@Then("close browser")
	public void UserCloseBrows() {
		driver.close();
	}

}
