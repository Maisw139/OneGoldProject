package testCases;


import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.OGDashboardPage;
import pageObjects.OGHomePage;
import pageObjects.OGLoginPage;
import pageObjects.OGRedeemCheckoutPage;
import pageObjects.OGRedeemPage;
import testBase.OGBaseClass;

public class TC_020_OG_RedeemWithCashBalance extends OGBaseClass {
	
	@Test (groups= {"Sanity", "Master"})
	public void test_RedeemWithCashBalance() 
	{
		logger.info("Starting TC_020_OG_RedeemWithCashBalance");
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
			dbpage.clickRedeem();
			
			OGRedeemPage redeempage= new OGRedeemPage (driver);
			redeempage.enterredeemQty();
			redeempage.clickAddToCartBtn();
			
			//select[@id='AssetId']
			//driver.findElement(By.xpath("//div[@class='selectize-dropdown single form-control']//div[@class='selectize-dropdown-content']")).click();
			//driver.findElement(By.xpath("//select[@id='AssetId']")).click();
			Thread.sleep(5000);
			
			driver.findElement(By.xpath("//input[@id='AssetId-selectized']")).click();
			driver.findElement(By.xpath("//span[starts-with(text(),'Cash Balance')]")).click();
			//WebElement paymentoptions=driver.findElement(By.xpath("//input[@id='AssetId-selectized']"));
			Thread.sleep(5000);
			//Select cashBalance=new Select (paymentoptions);
			//cashBalance.selectByVisibleText("Cash Balance");
			
			/*WebElement paymentoptions=driver.findElement(By.xpath("//input[@id='AssetId-selectized']"));
			paymentoptions.click();
			Thread.sleep(5000);
			Select cashBalance=new Select (paymentoptions);
			cashBalance.selectByVisibleText("Cash Balance");
			//driver.findElement(By.xpath("//span[normalize-space()='Cash Balance']")).click();*/


			//driver.findElement(By.xpath("//span[normalize-space()='Cash Balance']")).click();
			redeempage.clickCheckoutBtn();
			Thread.sleep(5000);
			OGRedeemCheckoutPage checkout=new OGRedeemCheckoutPage(driver);
			checkout.clickConfRedeem();
			
		

}

catch (Exception e) {
	Assert.fail();
}
}


}
