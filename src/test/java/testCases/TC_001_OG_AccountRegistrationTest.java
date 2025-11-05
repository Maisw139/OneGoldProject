package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.OGAccountRegistrationPage;
import pageObjects.OGHomePage;
import pageObjects.OGWelcomePage;
import testBase.OGBaseClass;

public class TC_001_OG_AccountRegistrationTest extends OGBaseClass {
	
	
	@Test (groups= {"Sanity", "Master"})
	public void test_SignUp() 
	{
		logger.info("Starting TC_001_OG_AccountRegistrationTest");
try {
		
			OGHomePage oghp = new OGHomePage(driver);
			
			oghp.clickSignUpBtn();
			
			OGAccountRegistrationPage regpage=new OGAccountRegistrationPage(driver);
			
			
			logger.info("Providing customer details.");
			
			regpage.setFirstName(randomString().toUpperCase());
			regpage.setLastName(randomString().toUpperCase());
			regpage.setEmail(randomString()+"@apmex.com");// randomly generated the email
			String password=randomAlphaNumeric();
			regpage.setPassword(password);
			regpage.setConfirmPassword(password);
			
			
			WebElement countryId=driver.findElement(By.xpath("//select[@id='countryId']"));
			countryId.click();
			Select countryName=new Select (countryId);
			countryName.selectByVisibleText("United States");
			driver.findElement(By.xpath("//option[normalize-space()='United States']")).click();
			
			
			WebElement currencyId=driver.findElement(By.xpath("//select[@id='SelectedCurrencyId']"));
			countryId.click();
			Select currencyName=new Select (currencyId);
			currencyName.selectByVisibleText("US Dollar (USD)");
			driver.findElement(By.xpath("//option[normalize-space()='US Dollar (USD)']")).click();
			
			
			WebElement accountType=driver.findElement(By.xpath("//select[@id='AccountType']"));
			countryId.click();
			Select accountTypeName=new Select (accountType);
			accountTypeName.selectByVisibleText("Individual");
			driver.findElement(By.xpath("//option[normalize-space()='Individual']")).click();
			
			
			WebElement heardUs=driver.findElement(By.xpath("//select[@id='HowHeardUs']"));
			countryId.click();
			Select heardUsName=new Select (heardUs);
			heardUsName.selectByVisibleText("APMEX");
			driver.findElement(By.xpath("//option[normalize-space()='APMEX']")).click();
			
			
			regpage.clickagreeTerms();
			
			regpage.clickCaptcha();
			Thread.sleep(80000);
			regpage.clickSignUpbtn();
			
			
			OGWelcomePage welcomePg=new OGWelcomePage (driver);
			
			
			
			
			String confmsg= welcomePg.getwelcomeMsg();
	        logger.info("verifying customer registration");
			
			if(confmsg.equals("Welcome to OneGold"))
			{
				
				logger.info("test passed..");
				Assert.assertTrue(true);
		
			}
			else
			{
				logger.warn("customer registration is not successful");
				logger.error("test failed..");
				Assert.assertTrue(false);
				
			}
			
			
			}
			catch(Exception e)
			{
				
				Assert.fail();
			}
			logger.info("********* finished TC_021_OG_AccountRegistrationTest ******");	
		}
		
			
			
			
			
			
			
			
			


}
	

