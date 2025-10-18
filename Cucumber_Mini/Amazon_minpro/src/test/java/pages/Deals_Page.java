package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Deals_Page {
	 WebDriver driver;
	 
	    By firstDeal = By.cssSelector("div[data-testid='deal-card']:nth-of-type(1) a");
	    By secondDeal = By.cssSelector("div[data-testid='deal-card']:nth-of-type(2) a");
	    By productTitle = By.id("productTitle");
	 
	    public Deals_Page(WebDriver driver){
	        this.driver = driver;
	    }
	 
	    //public String getDealsTitle() {
	    //    return driver.getTitle();
	    //}
	 
	    public void clickFirstDeal(){
	        driver.findElement(firstDeal).click();
	    }
	 
	    public void clickSecondDeal(){
	        driver.findElement(secondDeal).click();
	    }
	 
	    public String getProductName(){
	        return driver.findElement(productTitle).getText();
	    }

}
