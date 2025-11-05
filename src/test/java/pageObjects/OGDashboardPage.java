package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OGDashboardPage extends OGBasePage {
	
public OGDashboardPage(WebDriver driver){
		
		super(driver);
	}

@FindBy(xpath= "//span[normalize-space()='Welcome']")
WebElement msgHeading;

@FindBy (xpath="//a[normalize-space()='My Account'][1]")
WebElement myAccount;

@FindBy (xpath="//a[normalize-space()='Sign Out']")
WebElement signOut;

@FindBy (xpath="(//a[contains(@class,'')][normalize-space()='Buy'])[2]")
WebElement buy;

@FindBy (xpath="(//a[contains(@class,'')][normalize-space()='Sell'])[2]")
WebElement sell;

@FindBy (xpath="//a[normalize-space()='Fund']")
WebElement fund;

@FindBy (xpath="//a[contains(@class,'nav-link text-white font-weight-normal')][normalize-space()='Withdraw']")
WebElement withdraw;

@FindBy (xpath="(//a[@class='nav-link text-white font-weight-normal '][normalize-space()='Redeem'])[1]")
WebElement redeem;

@FindBy (xpath="//button[@id='buy-asset-buy-button']")
WebElement buyBtn ;

@FindBy (xpath="//button[@id='btn-trade-place-order']")
WebElement confmBuyBtn;



public boolean isMyDashboardExists()   // MyAccount Page heading display status
{
	try {
		return (msgHeading.isDisplayed());
	} catch (Exception e) {
		return (false);
	}
}

public void clickMyAccount() {
	
	myAccount.click();
}

public void clickSignOut() {
	
	signOut.click();
}

public void clickBuy() {
	
	buy.click();
}

public void clickSell() {
	
	sell.click();
}

public void clickFund() {
	
	fund.click();
}


public void clickWithdraw() {
	
	withdraw.click();
}

public void clickRedeem() {
	
	redeem.click();
}

public void clickBuyBtn() {
	
	buyBtn.click();
	
	
}


public void clickconfmBuyBtn() {
	
	confmBuyBtn.click();
}

}








