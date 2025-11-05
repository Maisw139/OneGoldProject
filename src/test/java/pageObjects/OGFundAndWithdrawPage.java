package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OGFundAndWithdrawPage extends OGBasePage {
public OGFundAndWithdrawPage(WebDriver driver){
		
		super(driver);
	}


@FindBy (xpath="(//div[@class='media py-4'])[1]")
WebElement bankWireFund;

@FindBy (xpath="(//div[@class='col-sm-10'])[2]")
WebElement CCFund;

@FindBy (xpath="(//div[@class='col-sm-10'])[4]")
WebElement bankAccountFund;

@FindBy (xpath="(//h4[@class='mb-2 font-w600'][normalize-space()='Bank Account'])[1]")
WebElement bankAccountWithdraw;

@FindBy (xpath="(//div[@class='col-sm-10'])[2]")
WebElement personalCheck;

@FindBy (xpath="//input[@id='funding-amount']")
WebElement fundAmount;

@FindBy (xpath="//input[@id='funding-amount']")
WebElement withdrawAmount;

@FindBy (xpath="//input[@id='BankName']")
WebElement bankName;

@FindBy (xpath="//input[@id='NameOnAccount']")
WebElement nameOnAccount;

@FindBy (xpath="//button[@id='button-funding-deposit-continue']")
WebElement continueBtn;







public void clickBankWire() {
	
	bankWireFund.click();
}


public void enterFundAmount() {
	
	fundAmount.sendKeys("4444");
}

public void enterWithdrawAmount() {
	
	withdrawAmount.sendKeys("222");
}

public void enterBankName() {
	
	bankName.sendKeys("Bank of America");
}


public void enterNameOnAccount() {
	
	nameOnAccount.sendKeys("Monisha Mondal");
	
}

public void clickCCFund() {
	
	CCFund.click();
}

public void clickBankAccountFund() {
	
	bankAccountFund.click();
}

public void clickbankAccountWithdraw() {
	
	bankAccountWithdraw.click();
}

public void clickpersonalCheck() {
	
	personalCheck.click();
}


public void clickContinue() {
	
	continueBtn.click();
}























}
