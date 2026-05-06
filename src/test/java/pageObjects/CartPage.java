package pageObjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage  extends BasePage{

	public CartPage(WebDriver driver) {
		super(driver);
	}
	
	
	//Locators
	By cartMsg = By.xpath("//h1[contains(text(),'Shopping Cart')]");
	
	//Action
	public boolean verifyCartMsgStatus() {
		
		 WebElement weightMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(cartMsg));
		 if (weightMsg.isDisplayed()) {
			 return true;
		 }else {
			 return false;
		 }
		
	}
}
