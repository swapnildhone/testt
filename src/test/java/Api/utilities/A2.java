package Api.utilities;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.concurrent.TimeUnit;


public class A2 {

    public static WebDriver driver;

    @BeforeTest
    public void Chrome() {
        WebDriverManager.edgedriver().setup();
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(priority = 0)
    public void Login() throws InterruptedException {
        driver.get("https://beta.ensotech.in/byc_platinum/views/login/");
        driver.findElement(By.xpath("//input[@id='username']")).sendKeys("supadm@ensotech.in");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("123123");
        driver.findElement(By.xpath("(//input[@type='submit'])[1]")).click();
        Thread.sleep(20000);

        String a = driver.findElement(By.xpath("//div[@class='alert alert-success']")).getText();//Success Login successful.

        System.out.println(a);
        Thread.sleep(2000);
    }


}
