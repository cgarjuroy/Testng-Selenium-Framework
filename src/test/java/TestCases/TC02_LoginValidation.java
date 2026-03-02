package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClasses.BaseClass;
import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccount;

public class TC02_LoginValidation extends BaseClass {
  @Test
  public void Login() {
	  try {
	  HomePage hp = new HomePage(driver);
	  hp.myAccountClick();
	  hp.login();
	  
	  LoginPage lp = new LoginPage(driver);
	  lp.emailAddress(p.getProperty("email"));
	  lp.password(p.getProperty("password"));
	  lp.login();
	  
	  MyAccount ma = new MyAccount(driver);
	  boolean myaccount_display = ma.myAccountIsDisplayed();
	  Assert.assertTrue(myaccount_display, "Message not displayed");
	  }
	  catch(Exception e) {
		  Assert.fail();
	  }
  }
}
