package testrunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="src/test/resources/Feature/Login.feature",
        glue = "stepdef",//MUST match package name of stepdefainition
        plugin = {"pretty", "html:target/cucumber-report.html"},//html report generate panrkaga
        monochrome = true//Cucumber console output simple & clean text format la print aagum and Color codes (red, green) remove aagum
)
public class RunCucumberTest {
}