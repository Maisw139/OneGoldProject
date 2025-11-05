package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.OGBuySellPage;
import pageObjects.OGDashboardPage;
import pageObjects.OGHomePage;
import pageObjects.OGLoginPage;
import testBase.OGBaseClass;

public class TC_006_OG_BuyWithCashBalance extends OGBaseClass{
	
	
		
		@Test (groups= {"Sanity", "Master"})
		public void test_buyWithCashBalance() 
		{
			logger.info("Starting TC_006_OG_BuyWithCashBalance");
	try {
			
				OGHomePage oghp = new OGHomePage(driver);
				

				//hp.clickMyAccount();

				oghp.clickLogin();
							
				logger.info("Clicked Signin");
				
		        OGLoginPage oglp= new OGLoginPage(driver);
				
				
				//driver.findElement(By.id("Email")).sendKeys("monisha.mondal@apmex.com");
				//driver.findElement(By.id("Password")).sendKeys("12345678");
				//driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
				
			    //lp.setValidEmail("monisha.mondal@apmex.com");
				//lp.setValidPassword("12345678");
				
				oglp.setValidEmail(rb.getString("email1")); // valid email, get it from properties file
				
				logger.info("Providing valid email from config.properties file");

				oglp.setValidPassword(rb.getString("password1")); // valid password, get it from properties file
	             
				logger.info("Providing valid password from config.properties file");
				
				oglp.clickLogin();
				
				logger.info("clicked login button");
			
				
				OGDashboardPage dbpage=new OGDashboardPage(driver);
				
				dbpage.clickBuy();
				
				
				OGBuySellPage buypage= new OGBuySellPage (driver);
				
				buypage.clickBuyAmount();
				buypage.clearBuyAmount();
				buypage.enterBuyAmount();
				buypage.clickBuyOptions();
				buypage.clickCashBalance();
				
				Thread.sleep(5000);
				dbpage.clickBuyBtn();
				Thread.sleep(5000);
				dbpage.clickconfmBuyBtn();
				Thread.sleep(5000);
				
	}
				
		
	
	catch (Exception e) {
			Assert.fail();
		}
		}
}

				
	
	
	
	
	
	
		
	


