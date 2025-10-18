package runner_pack;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		 features = "src/test/java/features",
		    glue = {"StepDefinition", "hooks"},
		    plugin = {
		      "pretty",
		      "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
		      "rerun:target/failedrerun.txt"
		    },
		    monochrome = true
		)

public class TestRunner  extends AbstractTestNGCucumberTests{
	 @Override
	 @DataProvider(parallel = true)
	 public Object[][] scenarios() {
		 return super.scenarios();
	 }

}
