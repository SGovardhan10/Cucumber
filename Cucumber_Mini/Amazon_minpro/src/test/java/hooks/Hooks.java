package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	public static WebDriver driver;
	
	@Before
	public void beforeEachScenario() {
		driver=new EdgeDriver();
		driver.manage().window().maximize();
	}
	
	@After
	public void afterEachScenario() {
		if(driver !=null) {
			driver.quit();
		}
	}
	

}
