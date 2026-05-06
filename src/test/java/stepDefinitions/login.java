package stepDefinitions;

import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pageObjects.HomePageObject;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class login {
	WebDriver driver;
	HomePageObject hp;
	LoginPage lp;
	MyAccountPage myacc;
	
	
	@Given("user navigates to the login page")
	public void user_navigates_to_the_login_page() {
	   BaseClass.getLogger().info("User navigating to login page");
	   hp = new HomePageObject(BaseClass.getWebDriver());
	   hp.myAccountBtnClick();
	   hp.clickLoginBtn();
	}

	@When("user logging in with email {string} and password {string}")
	public void user_logging_in_with_email_and_password(String email, String password) {
		 BaseClass.getLogger().info("User enters valid email and password");
		 lp = new LoginPage(BaseClass.getWebDriver());
		 lp.enterEmail(email);
		 lp.enterPwd(password);
		 lp.clickLoginBtn();
	    
	}

	@Then("user should be successfully logged in")
	public void user_should_be_successfully_logged_in() {
	    BaseClass.getLogger().info("validating successful login");
	    myacc =  new MyAccountPage(BaseClass.getWebDriver());
	    boolean loginStatus = myacc.loginMsg();
	    Assert.assertEquals(loginStatus, true);
	}


}
