package testCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.OGHomePage;
import pageObjects.OGLoginPage;
import pageObjects.OGDashboardPage;
import testBase.OGBaseClass;
import utilities.DataProviders;

public class TC_005_OG_ValidInvalidLoginTest extends OGBaseClass {

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
	public void test_OG_ValidInvalidLogin(String email, String pwd, String exp) {
		logger.info(" Starting TC_005_OG_ValidInvalidLoginTest ");

		try {
			OGHomePage oghp = new OGHomePage(driver);
			//hp.clickMyAccount();
			oghp.clickLogin();

			OGLoginPage oglp = new OGLoginPage(driver);
			oglp.setValidEmail(email);
			oglp.setValidPassword(pwd);
			oglp.clickLogin();

			
           OGDashboardPage dbpage=new OGDashboardPage(driver);
			
			boolean targetpage=dbpage.isMyDashboardExists();
			
		
			
			
			if (exp.equals("Valid")) {
				if (targetpage== true){
					
					System.out.println("Successfully signedin. Test passed");
					driver.findElement(By.xpath("//span[normalize-space()='Welcome']")).click();
					dbpage.clickSignOut();
					Assert.assertTrue(true);
				} else {
					Assert.assertTrue(false);
				}
			}

			if (exp.equals("Invalid")) {
				if (targetpage== true) {
					OGDashboardPage dbpage1=new OGDashboardPage(driver);
					driver.findElement(By.xpath("//span[normalize-space()='Welcome']")).click();
					dbpage1.clickSignOut();
					
					
					Assert.assertTrue(false);
				} else {
					Assert.assertTrue(true);
				}
			}

		} catch (Exception e) {
			Assert.fail();
		}

		logger.info(" Finished TC_003_LoginDataDrivenTest ");


	}
	}



