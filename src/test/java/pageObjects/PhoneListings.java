package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PhoneListings extends BasePage{
	
	//Constructor
	public PhoneListings(WebDriver driver) {
		super(driver);
	}
	
	//Locators
	
	By htcAddToCart = By.xpath("//*[@onclick = \"cart.add('28', '1');\"]");
	
	By addedToCartMsg = By.xpath("//*[@class = 'alert alert-success alert-dismissible']");
	
	
	//Actions
	public void addhtcPhoneToCart() {
		driver.findElement(htcAddToCart).click();
	}
	
	public boolean verifySuccessMsg() {
		WebElement msgBox = driver.findElement(addedToCartMsg);
		WebElement msgBoxVisibility = wait.until(ExpectedConditions.visibilityOf(msgBox));
		//String successMsg = msgBox.getText();
		System.out.println("------------------- successMsg -------------------    "+ msgBoxVisibility.getText());
		if (msgBoxVisibility.isDisplayed()) {
			return true;
		}else {
			return false;
		}
	}
	
}
