package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;



	@RunWith(Cucumber.class)
	@CucumberOptions(
			features = "src/test/resources/Features/Login.feature",
		    glue = "StepDefinations",
		    plugin = {"pretty", "json:target/report.json"},//OR here we are using Edit your account information	
		    monochrome = true
			
			
			
			)
	public class TestRunner {
	
}
