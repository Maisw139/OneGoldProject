package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OGRedeemCheckoutPage extends OGBasePage {
	
	public OGRedeemCheckoutPage (WebDriver driver) {
	
	super (driver);
}
	
@FindBy (xpath="//a[@id='submit-redeemorder']")
WebElement confRedeem;

public void clickConfRedeem() {
	
	confRedeem.click();
	
}
}
