package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OGRedeemPage extends OGBasePage {
	
public OGRedeemPage(WebDriver driver){
		
		super(driver);
	}

@FindBy (xpath="(//input[@id='item-toadd-qty-1'])[1]")
WebElement redeemQty;

@FindBy (xpath="(//a[@class='d-block py-2 pl-0 font-w600 add-to-cart-link'][normalize-space()='Add To Cart'])[2]")
WebElement addToCartBtn;

@FindBy (xpath="//button[@id='btn-checkout']")
WebElement checkoutBtn;


public void enterredeemQty() {
	
	redeemQty.sendKeys("1");
	
}

public void clickAddToCartBtn() {
	
	addToCartBtn.click();
	
}

public void clickCheckoutBtn() {
	
	checkoutBtn.click();
	
}






}
