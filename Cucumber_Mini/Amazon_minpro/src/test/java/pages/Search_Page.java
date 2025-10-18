package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Search_Page {
	WebDriver driver;
    By searchBox = By.id("twotabsearchtextbox");
    By firstResult = By.cssSelector("div.s-main-slot div[data-cel-widget='search_result_1']");
 
    public Search_Page(WebDriver driver){
        this.driver = driver;
    }
 
    public void searchFor(String item){
        driver.findElement(searchBox).sendKeys(item);
        driver.findElement(searchBox).submit();
    }
 
    public String getFirstResultText(){
        return driver.findElement(firstResult).getText();
    }

}
