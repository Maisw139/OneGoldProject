package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OGFundDepositWithdrawPage extends OGBasePage {
	
public OGFundDepositWithdrawPage(WebDriver driver){
		
		super(driver);
	}

@FindBy (xpath="(//button[normalize-space()='Confirm Deposit'])")
WebElement confDeposit;

@FindBy (xpath="(//button[normalize-space()='Confirm Withdraw'])[1]")
WebElement confWithdraw;





public void clickConfDeposit() {
	
	confDeposit.click();
}

public void clickconfWithdraw() {
	
	confWithdraw.click();
}

}
