package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.OGForgotPasswordPage;
import pageObjects.OGHomePage;
import pageObjects.OGLoginPage;
import testBase.OGBaseClass;

public class TC_004_OG_ForgotPasswordTest extends OGBaseClass {
	
	

	@Test (groups= {"Sanity", "Master"})
	public void test_ForgotPassword() {
		
			OGHomePage oghp = new OGHomePage(driver);
			oghp.clickLogin();

			OGLoginPage oglp = new OGLoginPage(driver);
			oglp.clickForgotPassword();
			
			OGForgotPasswordPage ogfpwdp=new OGForgotPasswordPage(driver);
			ogfpwdp.enterEmail();
			ogfpwdp.clickResetPassword();
			
			
			String pwdresetmsg= ogfpwdp.getPwdResetLinkMsg();
			
			if (pwdresetmsg.contains("Password Reset Email Sent")) {
				
				Assert.assertTrue(true);
			}
			
			else {
				
				Assert.assertTrue(false);
			}
	
	
	
	}	
	
	
	

}
