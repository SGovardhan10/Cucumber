package stepdefs;


import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

import com.aventstack.extentreports.Status;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.CommonMethods;

public class HomeSteps extends CommonMethods {
	
	
	@Given("I open the Amazon website")
	public void i_open_the_amazon_website() {
		
		   
		   System.setProperty("webdriver.edge.driver", "msedgedriver.exe");
	       driver = new EdgeDriver();
	       driver.manage().window().maximize();
	       driver.get("https://www.amazon.in");
	       

	}

	@Then("I should see the Amazon homepage title")
	public void i_should_see_the_amazon_homepage_title() {

		System.out.println("Title: " + driver.getTitle());
		verifyPageTitle(driver, "Amazon.in");
	}

	@Given("I am on the Amazon homepage")
	public void i_am_on_the_amazon_homepage() {
		verifyPageTitle(driver, "Amazon.in");
		config = new ConfigReader();
	}

	@When("I click on the Fashion section")
	public void i_click_on_the_fashion_section() {
		clickButton(By.xpath(config.getProperty("xpath.fashionButton")), driver);	
//		try {
//			clickButton(By.xpath(config.getProperty("xpath.fashionButton")), driver);	
//			Hooks.test.log(Status.PASS, "Clicked on Fashion section");
//		}catch(Exception e) {
//			Hooks.test.log(Status.FAIL, "Error Clicking on Fashion Section: " + e.getMessage());
//			Assert.fail("Step failed due to : "+e.getMessage());
//		}
//	
	}

	@Then("I should be redirected to the Fashion page")
	public void i_should_be_redirected_to_the_fashion_page() {
		verifyPageTitle(driver, "Fashion");
	}
}
