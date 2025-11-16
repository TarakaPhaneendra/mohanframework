package testScripts;


import org.testng.annotations.Test;

import baseTest.BaseTest;
import pageClasses.HomePage;
import pageClasses.RegistrationPage;



public class RegistrationScripts extends BaseTest{
  //  public WebDriver driver;

   

    @Test(groups= {"Regression","Smoke"})
    public void doRegistration(){

    	logger.info("Execution of doRegistration test script started");
    	
        HomePage HomePageObj = new HomePage(driver);
        HomePageObj.clickMyAccountTab();
        logger.info("clicked on my account tab");
        HomePageObj.clickOnRegisterLink();
        logger.info("clickOnRegisterLink");
        RegistrationPage RegistrationPageObj = new RegistrationPage(driver);

        RegistrationPageObj.setFirstName("Ande");
        RegistrationPageObj.setLastName("Taraka Phaneendra");
        RegistrationPageObj.setEmail("1234taraka@gmail.com");
        RegistrationPageObj.setTelephone("12345");
        RegistrationPageObj.setPassword("1234Tarak@");
        RegistrationPageObj.setConfirmPwd("1234Tarak@");
        
        logger.info("Entered all the mandatory fields");
        
        RegistrationPageObj.clickOnContinue();
    }

  
}
