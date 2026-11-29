package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public WebDriver driver;

	public LoginPage(WebDriver driver) {
		driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="Email")
	@CacheLookup
	WebElement txtEmail;

	@FindBy(id="Password")
	@CacheLookup
	WebElement txtPassword;

	@FindBy(id="Login")
	@CacheLookup
	WebElement txtLogin;

	@FindBy(id="Logout")
	@CacheLookup
	WebElement txtLogout;

	public void setUSername (String uname) {
		txtEmail.clear();
		txtEmail.sendKeys(uname);
	}
	public void setPassword (String pwd) {
		txtPassword.clear();
		txtPassword.sendKeys(pwd);
	}
	public void setLoginButton () {
		txtLogin.click();
	}
	public void setLogout () {
		txtLogout.click();
	}



}
