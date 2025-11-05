package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OGHomePage extends OGBasePage {
	
	public OGHomePage(WebDriver driver){
		
		super(driver);
	}
	
	//Web Elements
	
	@FindBy (xpath="//div[@class='header_nav_bar_action_signup']")
	WebElement signUpBtn;
	
	@FindBy(xpath="//div[@class='header_nav_bar_action_login']")
	WebElement logInBtn;
	
	@FindBy(linkText="Sign In")// sign in link 
	WebElement linkSignin;
	
	@FindBy(xpath="//li[normalize-space()='The email or password provided is incorrect.']")
	WebElement invdSignin;
	
	
		
		
		
	
	//Action methods
	
	public void clickSignUpBtn() 
	
	{
		signUpBtn.click();
		
	}
	
    public void clickLogin() 
	
	{
		logInBtn.click();
	}

    
    public String getInvalidMsg() {
    	
    	try {
    		return (invdSignin.getText());
    	}
    	catch (Exception e) {
    		
    		return (e.getMessage());
    	}
    	
    	
    }
    
    
    

}
