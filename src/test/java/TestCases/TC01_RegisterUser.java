package TestCases;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseClasses.BaseClass;
import PageObjects.HomePage;
import PageObjects.RegisterAccount;
import junit.framework.Assert;

public class TC01_RegisterUser extends BaseClass {	

	  @Test
	  public void registerAcc() {
		  try {
		  HomePage login = new HomePage(driver);
		  login.myAccountClick();
		  login.register();
		  
		  String password = randomAlphaNumeric();
		  
		  RegisterAccount reg = new RegisterAccount(driver);
		  reg.firstName(randomAlpha());
		  reg.lastName(randomAlpha());
		  reg.emailID(randomAlpha()+"@gmail.com");
		  reg.telephoneNumber(randomNumeric());
		  reg.password(password);
		  reg.confirmPassword(password);
		  reg.checkbox();
		  reg.submit();
		  
		  SoftAssert sb = new SoftAssert();
		  sb.assertEquals(reg.createdAcc(), "Your Account Has Been Created!");
		  sb.assertAll();
		  }
		  catch(Exception e) {
			  Assert.fail();
		  }
	  }
}
