package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OGLoginPage extends OGBasePage{
	
public OGLoginPage(WebDriver driver){
		
		super(driver);
	}
	
	//Web Elements
	
	@FindBy(xpath="(//input[@id='Email']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='Password']")// sign in link 
	WebElement password;
	
	
	
	//Web elements
	
		@FindBy(xpath="//input[@id='Email']")
		//@FindBy(name="Email")
		WebElement txtValidEmail;

		//@FindBy(xpath="//*[@id='Password'])") //"//input[@id='Password']"
		@FindBy (xpath="//input[@id='Password']")
		WebElement txtValidPassword;

		@FindBy(xpath="//button[normalize-space()='Sign In']")
		WebElement btnLogin;
		
		@FindBy (xpath="//h2[normalize-space()='Welcome Back!']") 
		WebElement pageMsgConfirmation;
		
		
		@FindBy (xpath="//a[normalize-space()='Forgot Password']")
		WebElement forgotPassword;
		
		
		
		
		//Action Methods
		




		public void setValidEmail(String email) {
			
			txtValidEmail.sendKeys(email);
		}
		
		


		public void setValidPassword(String password) {
			txtValidPassword.sendKeys(password);
		}

		public void clickLogin() {
			btnLogin.click();
		}

		
		
		
		public String getPageMsg() {
			
			try {
				return (pageMsgConfirmation.getText());
			}
					catch (Exception e) {
						
						return (e.getMessage());
					}
					
				}

		
		public void clickForgotPassword() {
			
			forgotPassword.click();
			
			
			
		}
		
		
		
		
		

	}




