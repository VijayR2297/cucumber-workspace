package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Dashboard extends BasePage{
	
	//constructor
	public Dashboard(WebDriver driver){
		super(driver);
	}
	
	//locator
	By phonesLocator = By.xpath("//*[contains(text(),'Phones & PDAs')]");
	
	//Actions
	public void clickOnPhones() {
		driver.findElement(phonesLocator).click();
	}
}
