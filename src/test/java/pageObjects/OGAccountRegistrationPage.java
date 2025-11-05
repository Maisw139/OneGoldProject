package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OGAccountRegistrationPage extends OGBasePage {
	
public OGAccountRegistrationPage(WebDriver driver) {
		
		super(driver);
	}

@FindBy (xpath="//input[@id='FirstName']")
WebElement txtFirstname;

@FindBy (xpath="//input[@id='LastName']")
WebElement txtLastname;

@FindBy (xpath="//input[@id='Email']")
WebElement txtEmail;

@FindBy (xpath="//input[@id='Password']")
WebElement txtPassword;

@FindBy (xpath="//input[@id='ConfirmPassword']")
WebElement txtConfirmPassword;

@FindBy (xpath="//select[@id='countryId']")
WebElement countryId;

@FindBy (xpath="//span[normalize-space()='India']")
WebElement country;

@FindBy (xpath="//select[@id='SelectedCurrencyId']")
WebElement currency;

@FindBy (xpath="//select[@id='AccountType']")
WebElement accountType;

@FindBy (xpath="//select[@id='HowHeardUs']")
WebElement howHeardUs;

@FindBy (xpath="//input[@id='AgreeTerms']")
WebElement agreeTerms;

@FindBy(xpath="//iframe[@title='reCAPTCHA']")
WebElement captcha;

@FindBy (xpath="//button[normalize-space()='Sign Up']")
WebElement signUpBtn;





public void setFirstName (String fname) {
	txtFirstname.sendKeys(fname);
}
	
public void setLastName (String lname) {
		txtLastname.sendKeys(lname);
}

public void setEmail (String email) {
	txtEmail.sendKeys(email);
}

public void setPassword (String password) {
	txtPassword.sendKeys(password);
}
	
public void setConfirmPassword (String password) {
	txtConfirmPassword.sendKeys(password);
}	


public void clickCountryId() {
	
	countryId.click();
}

public void clickCountry() {
	
	country.click();
}
 
public void clickSignUpbtn() {
	signUpBtn.click();
}


public void clickagreeTerms() {
	
	agreeTerms.click();
}


public void clickCaptcha() {
	
	captcha.click();
}











}
