package baseTest;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;

public class BaseTest {
public	WebDriver driver;
public Logger logger;

    @BeforeClass
    public  void setUP(){
    	
    	//creation of log4j2
    	logger = LogManager.getLogger(this.getClass());
    	
    	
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
