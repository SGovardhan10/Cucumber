package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Home_Page {
	 WebDriver driver;
	    By todaysDeal = By.linkText("Today's Deals");
	 
	    public Home_Page(WebDriver driver){
	        this.driver = driver;
	    }
	 
	    public void clickTodaysDeals(){
	        driver.findElement(todaysDeal).click();
	    }

}
