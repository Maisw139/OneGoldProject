package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OGBuySellPage extends OGBasePage {
	
	
public OGBuySellPage(WebDriver driver){
		
		super(driver);
	}


@FindBy (xpath="//input[@id='buyamount']")
WebElement buyAmount;

@FindBy (xpath="//input[@id='buyoz']")
WebElement buyOz;

@FindBy (xpath="//div[contains(@class,'selectize-control paymentPicker form-control single')]")
WebElement buyPmntOptions;

@FindBy (xpath="//span[starts-with(text(),'Cash Balance')]")
WebElement cashBalance;

@FindBy (xpath="//span[normalize-space()='Credit Card']")
WebElement creditCard;

@FindBy (xpath="//span[normalize-space()='Add new account']")
WebElement addNewCC;

@FindBy (xpath="//div[@id='card-number']")
WebElement cardNumber;

@FindBy (xpath="//div[@id='card-expiration-date']")
WebElement expDate;

@FindBy (xpath="//div[@id='card-verification-code']")
WebElement cvvCode;

@FindBy (xpath="//input[@id='AddressLine1']")
WebElement address;

@FindBy (xpath="//input[@id='City']")
WebElement city;

@FindBy (xpath="//input[@id='PostalCode']")
WebElement postalCode;

@FindBy (xpath="//button[@id='deposit-modal-submit-credit-card']")
WebElement submit;

@FindBy (xpath="//span[normalize-space()='Bank Account']")
WebElement bankAccount;

@FindBy (xpath="//span[normalize-space()='Personal Check']")
WebElement personalCheck;

@FindBy (xpath="//span[normalize-space()='Bank Wire']")
WebElement bankWire;







public void clickBuyAmount() {
	
	buyAmount.click();
}

public void clearBuyAmount() {
	
	buyAmount.clear();
	
}

public void enterBuyAmount() {
	
	buyAmount.sendKeys("3333");	
}

public void clickBuyOz() {
	
	buyOz.click();
}

public void clickBuyOptions() {
	
	buyPmntOptions.click();
}

public void clickCashBalance() {
	
	cashBalance.click();
}


public void clickCreditCard() {
	
	creditCard.click();
}

public void clickAddNewCC() {
	
	addNewCC.click();
}

public void clickCardNumber() {
	
	cardNumber.click();;
}

public void enterCardNumber() {
	
	cardNumber.sendKeys("4111 1111 1111 1111");
}

public void clickExpiryDate() {
	
	expDate.click();
}

public void enterExpiryDate() {
	
	cardNumber.sendKeys("09/2029");
}

public void clearCVV() {
	
	cvvCode.clear();
}

public void clickCVV() {
	
	cvvCode.click();
}


public void clearAddress() {
	
	address.clear();
}

public void clickAddress() {
	
	address.click();
}

public void clearCity() {
	
	city.clear();
}



public void clickCity() {
	
	city.click();
}


public void clearPostalCode() {
	
	postalCode.clear();
}



public void clickPostalCode() {
	
	postalCode.click();
}




public void clickSubmit() {
	
	submit.click();
}

public void clickBankAccount() {
	
	bankAccount.click();
}

public void clickPersonalCheck() {
	
	personalCheck.click();
}

public void clickBankWire() {
	
	bankWire.click();
}




}
