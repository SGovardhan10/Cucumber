package stepdefs;

import org.openqa.selenium.By;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.CommonMethods;
import utils.CommonMethods.ConfigReader;

public class SearchResultSteps extends CommonMethods  {
	@Given("I have Search Bar")
	public void i_have_search_bar() {
		config = new ConfigReader();
		isElementPresent(By.xpath(config.getProperty("xpath.searchBar")),driver);
	}

	@When("I search for Titan Edge")
	public void i_search_for_titan_edge() {
		sendKeys(By.xpath(config.getProperty("xpath.searchBar")), driver, config.getProperty("search.watchname"));
		clickButton(By.xpath(config.getProperty("xpath.submitButton")), driver);
	}

	@Then("I fetch the name and price of the first result")
	public void i_fetch_the_name_and_price_of_the_first_result() {
		String watchName = getElementText(By.xpath(config.getProperty("xpath.afterSearch4thWatchName")), driver);
	    String watchPrice = getElementText(By.xpath(config.getProperty("xpath.afterSearch4thWatchPrice")), driver);

	    System.out.println("Name: " + watchName);
	    System.out.println("Price: " + watchPrice);
	}
}
