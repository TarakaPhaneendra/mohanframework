package testScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageClasses.HomePage;
import pageClasses.RegistrationPage;

import java.time.Duration;

public class RegistrationScripts {
    public WebDriver driver;

    @BeforeClass
    public  void setUP(){
        driver = new ChromeDriver();
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://tutorialsninja.com/demo/");
        driver.manage().window().maximize();
    }

    @Test
    public void doRegistration(){

        HomePage HomePageObj = new HomePage(driver);
        HomePageObj.clickMyAccountTab();
        HomePageObj.clickOnRegisterLink();

        RegistrationPage RegistrationPageObj = new RegistrationPage(driver);

        RegistrationPageObj.setFirstName("Mohan");
        RegistrationPageObj.setLastName("Dev");
        RegistrationPageObj.setEmail("Nani123@gmail.com");
        RegistrationPageObj.setTelephone("12345");
        RegistrationPageObj.setPassword("Push12345");
        RegistrationPageObj.setConfirmPwd("Push12345");
        RegistrationPageObj.clickOnContinue();
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }
}
