package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MyAccountPage extends BasePage {

	//Constructor
	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	//Locator
	@FindBy(xpath = "//h2[normalize-space()='My Account']") WebElement loginSuccessMsg;
	//@FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Logout']") WebElement BtnLogout;
	By BtnLogout = By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Logout']");
	By successMessage = By.xpath("//div[@id='content']//h1");
	
	//Action Methods
	public boolean loginMsg() {
		wait.until(ExpectedConditions.visibilityOf(loginSuccessMsg));
		return loginSuccessMsg.isDisplayed();
	}
	
	public void logout() {
		WebElement clickLogout = driver.findElement(BtnLogout);
		wait.until(ExpectedConditions.visibilityOf(clickLogout));
	}
	
	public String checkSuccessMsg() {
		try {
			WebElement Message = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
			return Message.getText();
		}catch(Exception e){
			return (e.getLocalizedMessage());
		}
	} 
	

}
