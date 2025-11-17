package baseTest;


import java.io.File;
import java.io.FileReader;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;

public class BaseTest {
public	WebDriver driver;

public Logger logger;
public Properties propObj = new Properties();
//public Properties propObj;


   @BeforeClass(alwaysRun = true)
    
    @Parameters({"browser","environment"})
    public  void setUP(String browser, String env) throws Exception{
    	
    	// load properties file
    	
    	FileReader file = new FileReader(".\\src\\test\\java\\resources\\config.properties");
    //	propObj = new Properties();
    	propObj.load(file);    	
    	
    	//creation of log4j2
 	logger = LogManager.getLogger(this.getClass());
    	
    	System.out.println("Execution on "+env+"  environement");
    	
    	switch(browser.toLowerCase()) {
    	case "chrome": driver = new ChromeDriver(); break;
    	case "edge": driver = new EdgeDriver(); break;
    	case "firefox": driver = new FirefoxDriver(); break;
    	default:
    		System.out.println("browser is not correct");
    		break;
    	
    	}
    	
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get(propObj.getProperty("url"));
        driver.manage().window().maximize();
    }

   

    @AfterClass
    public void tearDown(){
        driver.quit();
    }
    
    public String captureScreen(String tname) {
    	
    	String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
    	
    	TakesScreenshot takesScreenshot = (TakesScreenshot)driver;
    	File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
    	
    	String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\"+ tname +"_" + timeStamp + ".png";
    File targetFile = new File(targetFilePath);
    
    sourceFile.renameTo(targetFile);
    
    return targetFilePath;
    
    
    }
}
