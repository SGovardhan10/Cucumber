package StepDefinition;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.Search_Page;

public class SearchFeature_steps {
	WebDriver driver = Hooks.driver;
    Search_Page Sp;
    String expected;
	
	@And("user searches for {string}")
	public void user_searches_for(String item) {
		 Sp = new Search_Page(driver);
	     Sp.searchFor(item);
	     expected=item;
	}
	
	@Then("Product containing the title as item name")
	public void Product_containing_the_title_as_item_name() {
		assertTrue(Sp.getFirstResultText().toLowerCase().contains(expected.toLowerCase()));
	}


}
