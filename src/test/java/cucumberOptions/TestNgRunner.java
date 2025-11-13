package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/features/firstProgram.feature", glue = "stepDefinition", monochrome = true, tags = "@RegressionTest"
		, plugin = { "pretty", "html:target/cucumber1.html", "json:target/cucumber1.json" }
)
public class TestNgRunner extends AbstractTestNGCucumberTests {

}
