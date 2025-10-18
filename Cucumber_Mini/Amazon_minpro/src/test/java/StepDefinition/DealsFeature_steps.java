package StepDefinition;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Deals_Page;
import pages.Home_Page;

public class DealsFeature_steps {
	WebDriver driver=Hooks.driver;
	Home_Page Hp;
	Deals_Page Dp;
	
	@Given("user opens the browser")
	public void user_opens_the_browser() {
		System.out.println("Browser initialized through Hooks");
	}
	
	@When("launch amazon {string}")
	public void launch_amazon(String am_url) {
		driver.get(am_url);
	}
	
	@Then("page title should contain {string}")
	public void page_title_should_contain (String title) {
		assertTrue(driver.getTitle().contains(title));
	}
	
	@When("user cliks on todays deals")
	public void user_cliks_on_todays_deals() {
		 Hp= new Home_Page(driver);
	     Hp.clickTodaysDeals();
	}
	
	@When("user opens first product")
	public void user_opens_first_product() {
		 Dp.clickFirstDeal();
	}
	
	@Then("product name should be visible")
	public void product_name_should_be_visible() {
		 assertFalse(Dp.getProductName().isEmpty());
	}
	
	@When("user navigate back and click secound product")
	public void user_navigate_back_and_click_secound_product() {
		 driver.navigate().back();
	     Dp.clickSecondDeal();
	}
	
	@And("user closes the browser")
	public void user_closes_the_browser() {
		driver.quit();
	}

}
