package stepdefs;

import org.openqa.selenium.By;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.CommonMethods;
import utils.CommonMethods.ConfigReader;

public class TitanSteps extends CommonMethods  {
	
	@Given("I am on the Titan watches page")
	public void i_am_on_the_titan_watches_page() {
		config = new ConfigReader();

		String watchTitle = getElementText(By.xpath(config.getProperty("xpath.watchTitle")), driver);
		if(watchTitle.equals("Titan")) {
			System.out.println("Yes it is Titan Page");
		}else {
			System.out.println("Not on Titan Page");
		}
	}

	@When("I locate the 4th row, 4th watch")
	public void i_locate_the_4th_row_4th_watch() {
		watchNameBeforeClicking = getElementText(By.xpath(config.getProperty("xpath.watchNameOnTitanPage")), driver);
	    watchPriceBeforeClicking = getElementText(By.xpath(config.getProperty("xpath.watchPriceOnTitanPage")), driver);

	       
	}

	@Then("I fetch and store the name and price")
	public void i_fetch_and_store_the_name_and_price() {
		
		System.out.println("Name before clicking: " + watchNameBeforeClicking);
	    System.out.println("Price before clicking: " + watchPriceBeforeClicking);
	    
	}

}
