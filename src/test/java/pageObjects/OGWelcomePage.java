package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OGWelcomePage extends OGBasePage {
	
	public OGWelcomePage (WebDriver driver) {
		
		super (driver);
	}
	
	
	@FindBy (xpath="//h2[normalize-space()='Welcome to OneGold']")
	WebElement welcomeMsg;
	
	
	public String getwelcomeMsg() {
		
		try {
			return (welcomeMsg.getText());
		}
				catch (Exception e) {
					
					return (e.getMessage());
				}
				
			}
	

}
