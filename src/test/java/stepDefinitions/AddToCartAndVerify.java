package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CartPage;
import pageObjects.Dashboard;
import pageObjects.HomePageObject;
import pageObjects.PhoneListings;

public class AddToCartAndVerify {

	WebDriver driver;
	Dashboard db;
	PhoneListings listings;
	HomePageObject hm;
	CartPage cp;
	
	@Given("user navigates to product listing through nav bar")
	public void user_navigates_to_product_listing_through_nav_bar() {
	   db = new Dashboard(BaseClass.getWebDriver());
	   db.clickOnPhones();
	}

	@When("user adds an item to the cart")
	public void user_adds_an_item_to_the_cart() {
		listings = new PhoneListings(BaseClass.getWebDriver());
		listings.addhtcPhoneToCart();
	}

	@Then("added to cart success message should be displayed")
	public void added_to_cart_success_message_should_be_displayed() {
		boolean messageStatus = listings.verifySuccessMsg();
		Assert.assertEquals(true, messageStatus);
	}

	@Given("user has added an item to the cart")
	public void user_has_added_an_item_to_the_cart() {
		 db = new Dashboard(BaseClass.getWebDriver());
		 db.clickOnPhones();
		 
	    listings = new PhoneListings(BaseClass.getWebDriver());
	    listings.addhtcPhoneToCart();

	    Assert.assertTrue(listings.verifySuccessMsg());
	}

	@When("user clicks on cart button")
	public void user_clicks_on_cart_button() {
		hm = new HomePageObject(BaseClass.getWebDriver());
		hm.clickCartBtn();
	   
	}

	@Then("cart page should display the added item")
	public void cart_page_should_display_the_added_item() {
		cp = new CartPage(BaseClass.getWebDriver());
		boolean cartPageMSgStatus = cp.verifyCartMsgStatus();
		Assert.assertEquals(cartPageMSgStatus, true);
	}

}


