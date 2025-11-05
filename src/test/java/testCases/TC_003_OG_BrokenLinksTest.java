package testCases;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import pageObjects.OGHomePage;
import pageObjects.OGLoginPage;
import testBase.OGBaseClass;

public class TC_003_OG_BrokenLinksTest extends OGBaseClass {
	
	@Test (groups= {"Sanity", "Master"})
	public void test_BrokenLinks()
	{
		logger.info("TC_003_OG_BrokenLinksTest");

		
			OGHomePage hp = new OGHomePage(driver);
			hp.clickLogin();;
						
			logger.info("Clicked Signin");
			
	        OGLoginPage lp= new OGLoginPage(driver);
	        lp.setValidEmail(rb.getString("email1")); // valid email, get it from properties file
			logger.info("Providing valid email from config.properties file");
			lp.setValidPassword(rb.getString("password1")); // valid password, get it from properties file
            logger.info("Providing valid password from config.properties file");
			lp.clickLogin();
			logger.info("clicked login button");
			
			
			List<WebElement> links=driver.findElements(By.tagName("a"));
			System.out.println(links.size());
			
			int brokenlinks=0;
			
			for(WebElement linkElement:links)
			{
				String hrefAttValue=linkElement.getAttribute("href");
				
				if(hrefAttValue==null || hrefAttValue.isEmpty())
				{
					System.out.println("Href attribute is null or empty.Not possible to check link");
					continue;
				}
				
				try
				{
					URL linkurl=new URL(hrefAttValue);
					HttpURLConnection conn=(HttpURLConnection)linkurl.openConnection();
					conn.connect();
					if(conn.getResponseCode()>=400)
					{
						System.out.println(hrefAttValue+"======>Broken link<======");
						brokenlinks++;
					}
					else 
					{
						System.out.println(hrefAttValue+"======>NOT Broken link");
					}
				}
				catch(Exception e){}
			}
			
			System.out.println("Total number of broken links:"+brokenlinks);
			
			
			
			

}
}
