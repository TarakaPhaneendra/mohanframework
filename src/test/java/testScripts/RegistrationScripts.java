package testScripts;


import org.testng.annotations.Test;

import baseTest.BaseTest;
import pageClasses.HomePage;
import pageClasses.RegistrationPage;



public class RegistrationScripts extends BaseTest{
  //  public WebDriver driver;

   

    @Test
    public void doRegistration(){

    	logger.info("Execution of doRegistration test script started");
    	
        HomePage HomePageObj = new HomePage(driver);
        HomePageObj.clickMyAccountTab();
        logger.info("clicked on my account tab");
        HomePageObj.clickOnRegisterLink();
        logger.info("clickOnRegisterLink");
        RegistrationPage RegistrationPageObj = new RegistrationPage(driver);

        RegistrationPageObj.setFirstName("Mohan");
        RegistrationPageObj.setLastName("Dev");
        RegistrationPageObj.setEmail("Nani123@gmail.com");
        RegistrationPageObj.setTelephone("12345");
        RegistrationPageObj.setPassword("Push12345");
        RegistrationPageObj.setConfirmPwd("Push12345");
        
        logger.info("Entered all the mandatory fields");
        
        RegistrationPageObj.clickOnContinue();
    }

  
}
