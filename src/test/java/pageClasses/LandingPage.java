package pageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import basePage.BasePage;

public class LandingPage extends BasePage{

	
	//constructor
	public LandingPage(WebDriver driver) {
		super(driver);
		
	}
	
	//locators
	@FindBy(xpath ="//h2[text()='My Account']")
	private WebElement myAccountText;
	

	//methods
	public boolean isLandingPageIsDisplayed() {
		
		try {
			return (myAccountText.isDisplayed());
		}
		catch(Exception e) {
			return false;
		}
	}
}
