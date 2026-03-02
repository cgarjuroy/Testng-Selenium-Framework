package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterAccount extends BasePage {
	
	//Constructors
	public RegisterAccount(WebDriver driver){
		super(driver);
	}
	
	//Locators
	@FindBy(css = "#input-firstname") WebElement txt_first_name;
	@FindBy(css = "#input-lastname	") WebElement txt_last_name;
	@FindBy(css = "#input-email") WebElement txt_email_id;
	@FindBy(css = "#input-telephone") WebElement txt_telephone_no;
	@FindBy(css = "#input-password") WebElement txt_password;
	@FindBy(css = "#input-confirm") WebElement txt_cnfrm_password;
	@FindBy(xpath = "//input[@name='agree']") WebElement ckb_agree;
	@FindBy(xpath = "//input[@type='submit']") WebElement btn_submit;
	@FindBy(xpath = "//div[@id='content']//h1") WebElement message;
	
	//Action Methods
	
	public void firstName(String firstname) {
		txt_first_name.sendKeys(firstname);
	}
	
	public void lastName(String lastname) {
		txt_last_name.sendKeys(lastname);
	}
	
	public void emailID(String email) {
		txt_email_id.sendKeys(email);
	}
	
	public void telephoneNumber(String telephone) {
		txt_telephone_no.sendKeys(telephone);
	}
	
	public void password (String password) {
		txt_password.sendKeys(password);
	}
	
	public void confirmPassword(String cnfpassword) {
		txt_cnfrm_password.sendKeys(cnfpassword);
	}
	
	public void checkbox() {
		ckb_agree.click();
	}
	
	public void submit() {
		btn_submit.submit();
	}
	
	public String createdAcc() {
		try {
		return message.getText();
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}
}
