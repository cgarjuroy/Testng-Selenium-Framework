package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	//Constructors
	public HomePage(WebDriver driver){
		super(driver);
	}
	
	//locators
	@FindBy(xpath = "//a[@title='My Account']") WebElement myAccount;
	@FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//li[1]") WebElement drp_register;
	@FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//li[2]") WebElement drp_login;
	
	//Action methods
	
	public void myAccountClick() {
		myAccount.click();
	}
	
	public void register() {
		drp_register.click();
	}
	
	public void login() {
		drp_login.click();
	}
}
