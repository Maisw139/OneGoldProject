package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.OGDashboardPage;
import pageObjects.OGFundDepositWithdrawPage;
import pageObjects.OGFundAndWithdrawPage;
import pageObjects.OGHomePage;
import pageObjects.OGLoginPage;
import testBase.OGBaseClass;

public class TC_016_OG_FundWithBankAccount extends OGBaseClass{
	
	@Test (groups= {"Sanity", "Master"})
	public void test_fundWithBankAccount() 
	{
		logger.info("Starting TC_016_OG_FundWithBankAccount");
	try {
		
			OGHomePage oghp = new OGHomePage(driver);
			

			

			oghp.clickLogin();
						
			logger.info("Clicked Signin");
			
	        OGLoginPage oglp= new OGLoginPage(driver);
			
			oglp.setValidEmail(rb.getString("email1")); // valid email, get it from properties file
			
			logger.info("Providing valid email from config.properties file");

			oglp.setValidPassword(rb.getString("password1")); // valid password, get it from properties file
	         
			logger.info("Providing valid password from config.properties file");
			
			oglp.clickLogin();
			
			logger.info("clicked login button");
			
			OGDashboardPage dbpage=new OGDashboardPage(driver);
			dbpage.clickFund();
			
			OGFundAndWithdrawPage fundpage=new OGFundAndWithdrawPage(driver);
			fundpage.clickBankAccountFund();
			
			fundpage.enterFundAmount();
			fundpage.clickContinue();
			
			OGFundDepositWithdrawPage confdeposit=new OGFundDepositWithdrawPage(driver);
			confdeposit.clickConfDeposit();
		
			
	}
	
	catch (Exception e) {
		Assert.fail();
		
		}
		}

		}
