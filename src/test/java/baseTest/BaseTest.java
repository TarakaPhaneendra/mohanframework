package baseTest;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.openqa.selenium.*;
import pageClasses.HomePage;
import pageClasses.RegistrationPage;

public class BaseTest {
public	WebDriver driver;
    @BeforeClass
    public  void setUP(){
        driver = new ChromeDriver();
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://tutorialsninja.com/demo/");
        driver.manage().window().maximize();
    }

   

    @AfterClass
    public void tearDown(){
        driver.quit();
    }
}
