package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount extends BasePage{
	
	//Constructors
	public MyAccount(WebDriver driver){
		super(driver);
	}
	
	//Locators
	@FindBy (xpath = "//div[@id='content']//h2[1]") WebElement myaccount;
	
	//Action Methods
	public boolean myAccountIsDisplayed() {
		return myaccount.isDisplayed();
	}
}
