package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccRegistrationPOM extends BasePage {
	
	//constructor
	public AccRegistrationPOM(WebDriver driver) {
		super(driver);
	}
	
	//locators
	
	By txtFirstName = By.xpath("//input[@id='input-firstname']");
	
	By txtLastName = By.xpath("//input[@id='input-lastname']");
	
	By txtEmail = By.xpath("//input[@id='input-email']");
	
	By txtTelephone = By.xpath("//input[@id='input-telephone']");
	
	By txtPassword = By.xpath("//input[@id='input-password']");
	
	By txtConfirmPwd = By.xpath("//input[@id='input-confirm']");
	
	By radioBtnSubscribeYes = By.xpath("//label[normalize-space()='Yes']");
	
	By chkPrivacyPolicy = By.xpath("//input[@name='agree']");
	
	By btnContinue = By.xpath("//input[@value='Continue']");
	
	
	
	//Actions
	public void addFirstName(String fname) {
		driver.findElement(txtFirstName).sendKeys(fname);
	}
	public void addSecondName(String sName) {
		driver.findElement(txtLastName).sendKeys(sName);	
	}
	
	public void addEmail(String email) {
		driver.findElement(txtEmail).sendKeys(email);
	}
	
	public void addMobile(String mobile) {
		driver.findElement(txtTelephone).sendKeys(mobile);
	}
	
	public void addPwd(String pwd) {
		driver.findElement(txtPassword).sendKeys(pwd);
	}
	
	public void confirmPwd(String pwd) {
		driver.findElement(txtConfirmPwd).sendKeys(pwd);
	}
	
	public void subscribeRadioBtn() {
		driver.findElement(radioBtnSubscribeYes).click();

	}
	
	public void privacyPolicyChkBtn() {
		driver.findElement(chkPrivacyPolicy).click();
	}
	
	public void continueBtn() {
		driver.findElement(btnContinue).click();
	}
	
}
