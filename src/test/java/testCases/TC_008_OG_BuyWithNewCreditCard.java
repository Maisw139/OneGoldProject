package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.OGBuySellPage;
import pageObjects.OGDashboardPage;
import pageObjects.OGHomePage;

import pageObjects.OGLoginPage;
import testBase.OGBaseClass;

public class TC_008_OG_BuyWithNewCreditCard extends OGBaseClass {

	@Test (groups= {"Sanity", "Master"})
	public void test_buyWithNewCreditCard() throws InterruptedException 
	{
		logger.info("Starting TC_008_OG_BuyWithNewCreditCard");
try {
		
			OGHomePage oghp = new OGHomePage(driver);
			

			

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
			
			buypage.clickBuyOptions();
			buypage.clickCreditCard();
			
			Thread.sleep(3000);
			
			driver.findElement(By.xpath("//div[@class='selectize-control single']//div[@class='selectize-input items full has-options has-items']")).click();
			
			buypage.clickAddNewCC();
			
			Thread.sleep(3000);
			
			driver.findElement(By.className("modal-dialog"));
			
			
			buypage.clickCardNumber();
			WebElement ele1=driver.findElement(By.id("card-number"));
			Actions act1= new Actions(driver);
			act1.sendKeys(ele1, "4111 1111 1111 1111").build().perform();
			
			buypage.clickExpiryDate();
			WebElement ele2=driver.findElement(By.id("card-expiration-date"));
			Actions act2= new Actions(driver);
			act2.sendKeys(ele2, "09/29").build().perform();
			
			buypage.clickCVV();
			WebElement ele3=driver.findElement(By.id("card-verification-code"));
			Actions act3= new Actions(driver);
			act3.sendKeys(ele3, "999").build().perform();
			
			buypage.clearAddress();
			buypage.clickAddress();
			WebElement ele4=driver.findElement(By.id("AddressLine1"));
			Actions act4= new Actions(driver);
			act4.sendKeys(ele4, "504 Canterbury Road").build().perform();
			
			buypage.clearCity();
			buypage.clickCity();
			WebElement ele5=driver.findElement(By.id("City"));
			Actions act5= new Actions(driver);
			act5.sendKeys(ele5, "Pittsburg").build().perform();
			
			buypage.clearPostalCode();
			buypage.clickPostalCode();
			WebElement ele6=driver.findElement(By.id("PostalCode"));
			Actions act6= new Actions(driver);
			act6.sendKeys(ele6, "66762").build().perform();
			
			
			
			
			WebElement selectState=driver.findElement(By.xpath("//select[@id='StateProvinceId']"));
			selectState.click();
			Select state=new Select (selectState);
			state.selectByVisibleText("Kansas");
			
			WebElement selectCountry=driver.findElement(By.xpath("//select[@id='CountryId']"));     
			selectCountry.click();
			Select country=new Select (selectCountry);
			country.selectByVisibleText("United States");
			
			buypage.clickSubmit();
			
			Thread.sleep(2000);
			buypage.clickBuyAmount();
			buypage.clearBuyAmount();
			buypage.enterBuyAmount();
			
			dbpage.clickBuyBtn();
			dbpage.clickconfmBuyBtn();
			
}



catch (Exception e) {
		Assert.fail();
	}
	}
	
}
	
	

