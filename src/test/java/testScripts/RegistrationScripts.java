package testScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import baseTest.BaseTest;
import pageClasses.HomePage;
import pageClasses.RegistrationPage;

import java.time.Duration;

public class RegistrationScripts extends BaseTest{
  //  public WebDriver driver;

   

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

  
}
