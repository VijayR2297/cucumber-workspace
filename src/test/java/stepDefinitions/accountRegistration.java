package stepDefinitions;

import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AccRegistrationPOM;
import pageObjects.HomePageObject;
import pageObjects.MyAccountPage;

public class accountRegistration {
	
	WebDriver driver;
	HomePageObject hp;
	AccRegistrationPOM regpage;
	MyAccountPage myacc;

	@Given("user navigates to the Registration page")
	public void user_navigates_to_the_registration_page() {
	BaseClass.getLogger().info("navigating to registration page");
	   hp = new HomePageObject(BaseClass.getWebDriver());
	   hp.myAccountBtnClick();
	   hp.accRegisterBtnClick();
	  
	}

	@When("user enters the details into below fields")
	public void user_enters_the_details_into_below_fields(DataTable dataTable) {
	BaseClass.getLogger().info("Adding required fields");
		Map<String, String> dataMap = dataTable.asMap(String.class,String.class);
		
		regpage = new AccRegistrationPOM(BaseClass.getWebDriver());
		regpage.addFirstName(dataMap.get("firstName"));
		regpage.addSecondName(dataMap.get("lastName"));
		regpage.addEmail(BaseClass.randomAlphaNumeric()+"@gmail.com");
		regpage.addMobile(dataMap.get("telephone"));
		regpage.addPwd(dataMap.get("password"));
		regpage.confirmPwd(dataMap.get("password"));	
	}


	@When("user clicks on news letter")
	public void user_clicks_on_news_letter() {
	BaseClass.getLogger().info("clicking subscribe yes");
	   regpage.subscribeRadioBtn();
	}

	@When("user clicks on privacy policy")
	public void user_clicks_on_privacy_policy() {
	BaseClass.getLogger().info("clicking privacy policy");
		 regpage.privacyPolicyChkBtn();
	}

	@When("user clicks on continue button")
	public void user_clicks_on_continue_button() {
	BaseClass.getLogger().info("clicking continue button");
	   regpage.continueBtn();
	}

	@Then("the user account should get created successfully")
	public void the_user_account_should_get_created_successfully() {
		BaseClass.getLogger().info("Cheking success message");
		myacc = new MyAccountPage(BaseClass.getWebDriver());
	    String successMsg = myacc.checkSuccessMsg();
	    Assert.assertEquals(successMsg, "Your Account Has Been Created!");
	}
	
}
