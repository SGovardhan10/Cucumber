package stepdefs;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.aventstack.extentreports.Status;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.CommonMethods;
import utils.CommonMethods.ConfigReader;

public class ProductSteps extends CommonMethods {
	String watchNameAfterClicking;
	String watchPriceAfterClicking;

	@Given("I have stored the watch name and price")
	public void i_have_stored_the_watch_name_and_price() {
		config = new ConfigReader();

	    System.out.println("Name : "+watchNameBeforeClicking+"\nPrice : "+watchPriceBeforeClicking);
	}

	@When("I click on the 4th row, 4th watch")
	public void i_click_on_the_4th_row_4th_watch() {
	    clickButton(By.xpath(config.getProperty("xpath.4thWatch")), driver);

		
		String originalWindow = driver.getWindowHandle();
	       for (String winHandle : driver.getWindowHandles()) {
	           if (!winHandle.equals(originalWindow)) {
	               driver.switchTo().window(winHandle);
	           }
	       }


	       watchNameAfterClicking = getElementText(By.xpath(config.getProperty("xpath.watchNameOnProductPage")), driver);
	       watchPriceAfterClicking = getElementText(By.xpath(config.getProperty("xpath.watchPriceOnProductPage")), driver);


	}

	@Then("I fetch and compare the name and price on the product page")
	public void i_fetch_and_compare_the_name_and_price_on_the_product_page() {
		if (watchNameAfterClicking.contains(watchNameBeforeClicking) && watchPriceBeforeClicking.equals(watchPriceAfterClicking)) {
	           System.out.println("Name and price are the same before and after clicking.");

	       } else {
	           System.out.println("Name and price are different before and after clicking.");

	       }
	}
	
	@Given("I am on the watch product page")
	public void i_am_on_the_watch_product_page() {
		config = new ConfigReader();
		verifyPageTitleContains(driver, "titan");

	}

	@Then("I fetch the specifications of the watch")
	public void i_fetch_the_specifications_of_the_watch() {
		String specifications = getElementText(By.xpath(config.getProperty("xpath.watchSpecs")), driver);
        System.out.println("Specifications: " + specifications);
	}

	@Then("I check if the Add to Cart button is clickable")
	public void i_check_if_the_add_to_cart_button_is_clickable() {
		Assert.assertTrue(isElementClickable(By.xpath(config.getProperty("xpath.addToCartButton")), driver));
	    System.out.println("Add to Cart button is clickable.");
	}

	@Then("I check if the Buy Now button is clickable")
	public void i_check_if_the_buy_now_button_is_clickable() {
		Assert.assertTrue(isElementClickable(By.xpath(config.getProperty("xpath.buyNowButton")), driver));
	    System.out.println("Buy now button is clickable.");
	}
}
