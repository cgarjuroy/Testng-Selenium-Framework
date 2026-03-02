package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	//Constructors
	public LoginPage(WebDriver driver){
		super(driver);
	}
	
	//Locators
	@FindBy(css = "#input-email") WebElement txt_email;
	@FindBy(css = "#input-password") WebElement txt_password;
	@FindBy(xpath = "//input[@type='submit']") WebElement btn_login;
	
	//Action Methods
	public void emailAddress(String email) {
		txt_email.sendKeys(email);
	}
	
	public void password(String password) {
		txt_password.sendKeys(password);
	}
	
	public void login() {
		btn_login.click();
	}

}
