package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePageObject extends BasePage {

	// Constructor
	
	public HomePageObject(WebDriver driver) {
		super(driver);
		
	}
	
	//Locators
	
	@FindBy(xpath= "//a[@title='My Account']") WebElement BtnMyAccount;
	@FindBy(xpath= "//a[normalize-space()='Register']") WebElement BtnRegisterAcc;
	@FindBy(xpath = "//a[normalize-space()='Login']" ) WebElement BtnLogin;
	By cartButton = By.xpath("//*[text()= \"Shopping Cart\"]");
	
	//Action Methods
	
	public void myAccountBtnClick() {
		BtnMyAccount.click();
	}
	
	public void accRegisterBtnClick() {
		BtnRegisterAcc.click();
	}
	
	public void clickLoginBtn() {
		BtnLogin.click();
	}
	
	public void clickCartBtn() {
		driver.findElement(cartButton).click();
	}
	

}
