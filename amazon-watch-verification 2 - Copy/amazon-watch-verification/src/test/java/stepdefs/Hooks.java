package stepdefs;

//Hooks.java
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Hooks {
 public static ExtentReports extent;
 public static ExtentTest test;
 
 public static Scenario scenario;

 @Before
 public void setUpScenario(io.cucumber.java.Scenario sc) {
     if (extent == null) {
         ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
         extent = new ExtentReports();
         extent.attachReporter(spark);
     }
     test = extent.createTest(sc.getName());
     scenario = sc;
 }

 @After
 public void tearDownScenario(io.cucumber.java.Scenario scenario) {
     extent.flush();
 }
}
