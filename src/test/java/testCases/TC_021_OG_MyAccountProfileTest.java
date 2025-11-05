package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.OGDashboardPage;
import pageObjects.OGHomePage;
import pageObjects.OGLoginPage;
import testBase.OGBaseClass;

public class TC_021_OG_MyAccountProfileTest extends OGBaseClass {
	
	@Test (groups= {"Sanity", "Master"})
	public void test_MyAccountProfile() 
	{
		logger.info("Starting TC_021_OG_MyAccountProfileTest");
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
			
			//driver.findElement(By.xpath("//span[normalize-space()='Welcome']")).click();
			
			WebElement welcome=driver.findElement(By.xpath("//span[normalize-space()='Welcome']"));
			welcome.click();
			Thread.sleep(5000);
		
			WebElement ele3=driver.findElement(By.xpath("//i[@class='fa fa-fw fa-cog text-gray mr-1']"));
			Actions act3= new Actions(driver);
			act3.click(ele3).build().perform();
			
			Thread.sleep(5000);
			
			String URL= driver.getCurrentUrl();
			if (URL.contains("https://test.onegold.com/app/manage?cb=1"))
			{
				System.out.println("Test passed"+" "+URL );
				
			}
			
			else
			{

				System.out.println("Test failed");
			}
			
			driver.findElement(By.xpath("//span[normalize-space()='Welcome']")).click();
			
			Thread.sleep(5000);
			
			OGDashboardPage dbpage=new OGDashboardPage(driver);

			dbpage.clickSignOut();
				
			logger.info("clicked logout button");
				
}
			
			
	catch (Exception e) {
		
		Assert.fail();
	}

		}		 
			 
		
			
	
	

}
