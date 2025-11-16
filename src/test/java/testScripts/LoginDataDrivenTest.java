package testScripts;

import org.testng.annotations.Test;

import Utilities.DataProviders;
import baseTest.BaseTest;
import pageClasses.HomePage;
import pageClasses.LandingPage;
import pageClasses.LoginPage;

public class LoginDataDrivenTest extends BaseTest{


@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups= {"P1","Sanity","Regression","Login"})
public void performLoginWithDifferentData(String username, String pwd, String expectedCase) {
	
	logger.info("Starting performLoginWithDifferentData script");
	
	HomePage  HomePageObj = new HomePage(driver);
	HomePageObj.clickMyAccountTab();
	logger.debug("clicked on my account tab");
	HomePageObj.clickOnLoginLink();
	
	LoginPage LoginPageObj = new LoginPage(driver);
	LoginPageObj.login(username, pwd);
	
	LandingPage LandingPageObj = new LandingPage(driver);
	boolean isLoggedIn = LandingPageObj.isLandingPageIsDisplayed();
	
	if(isLoggedIn) {
		logger.info("logged in successfully");
		LandingPageObj.performLogout();
	}else {
		logger.info("Not successfully logged in");
	}
	
	
	boolean expectedflag = true;
	if(expectedCase == "Valid") expectedflag = true;
	else expectedflag = false;
	
	if(isLoggedIn == expectedflag) {
		logger.info("Validation is passed");
	}else {
		logger.info("Validation is failed");
	}
	
}
}
