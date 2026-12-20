package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


@RunWith(Cucumber.class)
@CucumberOptions(
		features = { ".//src/test/resources/features" }, 
		glue = { "stepdefinitions", "Hooks" }, 
		dryRun = false, 
		plugin = { "pretty", "html:reports/myreport.html", }, 
		monochrome = false, 
		publish = false
)

public class TestRunner {
}
