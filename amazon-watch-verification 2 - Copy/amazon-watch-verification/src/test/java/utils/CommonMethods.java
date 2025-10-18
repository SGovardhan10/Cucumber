package utils;

import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import org.openqa.selenium.support.ui.*;
import org.testng.Assert;

// File input and property files
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;
import java.util.Properties;



import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.UUID;


// For Extent Reports
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import stepdefs.Hooks;


public class CommonMethods {
	
	public static WebDriver driver;
	public ConfigReader config;
	
	
	public static String watchNameBeforeClicking;
	public static String watchPriceBeforeClicking;

    // Wait for visibility of element
	public static ExtentReports extent;
    public static ExtentTest test;
    public static ExtentSparkReporter sparkReporter;

    public static WebElement waitForElement(By locator, WebDriver driver, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    }

    // Check if element is clickable
    public static boolean isElementClickable(By locator, WebDriver driver) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(locator));
        	Hooks.test.log(Status.PASS, "Element is Clickable : "+locator);
            return true;
        } catch (Exception e) {
			Hooks.test.log(Status.FAIL, "Element not Clicking " + e.getMessage());
			String name = logScenarioName();
			takeScreenshot(name);
			CommonMethods.logError("Failed :", e);
			
	        Assert.fail();
            return false;
        }
    }

    // Get text of an element
    public static String getElementText(By locator, WebDriver driver) {
    	try {    	
    		String txt = waitForElement(locator, driver, 30).getText().trim();
        	Hooks.test.log(Status.PASS, "Successfully got Element Text : "+locator);
        	return txt;
    	}catch(Exception e) {
			Hooks.test.log(Status.FAIL, e.getMessage());
			String name = logScenarioName();
			takeScreenshot(name);
			CommonMethods.logError("Failed :", e);
	        Assert.fail();

    	}
		return null;
    }

    // Click a button
    public static void clickButton(By locator, WebDriver driver) {
        try {
        	
        	
        	driver.findElement(locator).click();
        	Hooks.test.log(Status.PASS, "Successfully clicked on Button : "+locator);
//			if (isElementClickable(locator, driver)) {
//			    driver.findElement(locator).click();
//			    Hooks.test.log(Status.PASS, "Clicked on Fashion section");
//			} else {
//			    System.out.println("Button not clickable: " + locator.toString());
//			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			Hooks.test.log(Status.FAIL, "Error Clicking " + e.getMessage());
			String name = logScenarioName();
			takeScreenshot(name);
			CommonMethods.logError("Failed : ", e);
	        Assert.fail();
			
			throw new RuntimeException(e);
			
		}
    }

    public static void sendKeys(By locator,WebDriver driver,String value) {
    	
    	try {    		
    		WebElement element=driver.findElement(locator);
    		element.sendKeys(value);
        	Hooks.test.log(Status.PASS, "Successfully Send Keys : "+locator);
    	}catch(Exception e) {
    		Hooks.test.log(Status.FAIL, e);
    		String name = logScenarioName();
			takeScreenshot(name);
    		CommonMethods.logError("Failed to open Amazon", e);
	        Assert.fail();
    		
    	}
    }

    // Check if element exists
    public boolean isElementPresent(By locator, WebDriver driver) {
        return !driver.findElements(locator).isEmpty();
    }

    // Check if button is enabled
    public boolean isButtonEnabled(By locator, WebDriver driver) {
        try {
        	boolean b = driver.findElement(locator).isEnabled();
        	Hooks.test.log(Status.PASS, "Button is Enabled : "+locator);        	
        	return b;
        } catch (Exception e) {
        	Hooks.test.log(Status.FAIL, e.getMessage());
        	String name = logScenarioName();
			takeScreenshot(name);
			CommonMethods.logError("Failed to open Amazon", e);
	        Assert.fail();
            return false;
        }
    }


    
    public boolean verifyPageTitle(WebDriver driver, String expectedTitle) {
    	try {
    		boolean name = driver.getTitle().startsWith(expectedTitle);
        	Hooks.test.log(Status.PASS, "Expected title is same as Actual : "+expectedTitle);        	
        	return name;
        } catch (Exception e) {
        	Hooks.test.log(Status.FAIL, e.getMessage());
        	String name = logScenarioName();
			takeScreenshot(name);
			CommonMethods.logError("Failed :", e);
	        Assert.fail();
            return false;
        }
    }
    public boolean verifyPageTitleContains(WebDriver driver, String expectedTitle) {
    	try {
    		boolean name = driver.getTitle().contains(expectedTitle);
        	Hooks.test.log(Status.PASS, "Expected title is same as Actual : "+expectedTitle);        	
        	return name;
        } catch (Exception e) {
        	Hooks.test.log(Status.FAIL, e.getMessage());
        	String name = logScenarioName();
			takeScreenshot(name);
			CommonMethods.logError("Failed :", e);
	        Assert.fail();
            return false;
        }
    }
    
    

    public class ConfigReader {
        private Properties properties;
     
        public ConfigReader() {
            properties = new Properties();
            try {
                FileInputStream fis = new FileInputStream("src/test/java/utils/config.properties");
                properties.load(fis);
            } catch (IOException e) {
    			Hooks.test.log(Status.FAIL, e.getMessage());
            }
        }
     
        public String getProperty(String key) {
            return properties.getProperty(key);
        }
    }
    
    public static String logScenarioName() {
    	String name = Hooks.scenario.getName();
    	return name;
    }
    
    private static void takeScreenshot(String testCaseName) {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
 
        // Ensure the screenshots directory exists
        File screenshotsDir = new File("screenshots");
        if (!screenshotsDir.exists()) {
            screenshotsDir.mkdir();
        }
 
        String filePath = "screenshots/" + testCaseName + "_" + timestamp + ".png";
 
        try {
            FileUtils.copyFile(srcFile, new File(filePath));
            System.out.println("📷 Screenshot saved: " + filePath);
        } catch (IOException e) {
            System.err.println("❗ Failed to save screenshot: " + e.getMessage());
        }
    }
    
    public static final Logger logger = LogManager.getLogger(CommonMethods.class);

    public static void logError(String message, Exception e) {
        logger.error(message, e);
    }

    public static void logInfo(String message) {
        logger.info(message);
    }

    public static void logDebug(String message) {
        logger.debug(message);
    }


}


