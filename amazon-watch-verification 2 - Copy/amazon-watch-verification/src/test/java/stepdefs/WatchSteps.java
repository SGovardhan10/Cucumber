package stepdefs;

import org.openqa.selenium.By;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.CommonMethods;
import utils.CommonMethods.ConfigReader;

public class WatchSteps extends CommonMethods {

	@Given("I am on the Watches page")
	public void i_am_on_the_watches_page() {
		config = new ConfigReader();
		verifyPageTitleContains(driver, "Watches");
	}

	@When("I select the Titan brand logo")
	public void i_select_the_titan_brand_logo() {
	      clickButton(By.xpath(config.getProperty("xpath.titanButton")), driver);

	}

	@Then("I should see only Titan watches listed")
	public void i_should_see_only_titan_watches_listed() {
		String watchTitle = getElementText(By.xpath(config.getProperty("xpath.watchTitle")), driver);
		if(watchTitle.equals("Titan")) {
			System.out.println("Yes it is Titan Page");
		}else {
			System.out.println("Not on Titan Page");
		}
		
		
	}
}
