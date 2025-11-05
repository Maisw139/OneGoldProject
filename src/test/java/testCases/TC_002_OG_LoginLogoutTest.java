package testCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.OGHomePage;
import pageObjects.OGLoginPage;
import pageObjects.OGDashboardPage;
import testBase.OGBaseClass;

public class TC_002_OG_LoginLogoutTest extends OGBaseClass {
	
	@Test (groups= {"Sanity", "Master"})
	public void test_Login() 
	{
		logger.info("Starting TC_002_OG_LoginTest");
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
			
			boolean targetpage=dbpage.isMyDashboardExists();
			
			Assert.assertEquals(targetpage, true);

			
			/*String URL= driver.getCurrentUrl();
			if (URL.contains("https://testsite.apmex.com/account/myaccount"))
			{
				System.out.println("Test passed"+" "+URL );
				
			}
			
			else
			{

				System.out.println("Test failed");
}*/        driver.findElement(By.xpath("//span[normalize-space()='Welcome']")).click();

		   dbpage.clickSignOut();
			
			logger.info("clicked logout button");
			
}
			
			
catch (Exception e) {
	
	Assert.fail();
}

	}
}


			
			 


