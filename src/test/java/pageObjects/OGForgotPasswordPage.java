package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OGForgotPasswordPage extends OGBasePage {
	
	public OGForgotPasswordPage(WebDriver driver) {
	
	super (driver);

}
	@FindBy (xpath="//a[normalize-space()='Forgot your password?']")
	WebElement forgotPassword;
	
	@FindBy (xpath="//input[@id='Email']")
	WebElement emailAddress;
	
	
	@FindBy (xpath="//button[normalize-space()='Reset Password']")
	WebElement resetPassword;
	
	@FindBy (xpath="//h2[normalize-space()='Password Reset Email Sent']")
	WebElement pwdResetMsg;
	
	
	
	
	public void clickForgotPassword() {
		
		forgotPassword.click();
		
		
	}
	
	
	
	
	public void enterEmail() {
		
		emailAddress.sendKeys("monisha.mondal@apmex.com");
		
	}
	
	
	public void clickResetPassword() {
	
		resetPassword.click();
		
		
	}
	
	
public String getPwdResetLinkMsg() {
    	
    	try {
    		return (pwdResetMsg.getText());
    	}
    	catch (Exception e) {
    		
    		return (e.getMessage());
    	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}	
	
	
	
	
	
	
}
