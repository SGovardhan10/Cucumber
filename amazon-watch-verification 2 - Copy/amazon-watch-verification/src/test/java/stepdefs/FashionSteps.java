package stepdefs;

import org.openqa.selenium.By;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.CommonMethods;
import utils.CommonMethods.ConfigReader;

public class FashionSteps extends CommonMethods {

	@Given("I am on the Fashion page")
	public void i_am_on_the_fashion_page() {
		config = new ConfigReader();
		verifyPageTitle(driver, "Fashion");
	}

	@When("I click on the Watches category")
	public void i_click_on_the_watches_category() {
	       clickButton(By.xpath(config.getProperty("xpath.watchesButton")), driver);
	}

	@Then("I should be redirected to the Watches page")
	public void i_should_be_redirected_to_the_watches_page() {
		verifyPageTitleContains(driver, "Watches");
	}
}
