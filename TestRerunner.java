package cucumberOptions;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = {"@target/failed_rerun.txt"},
        glue = {"stepDefinitions"},
        plugin = {"pretty","html:target/cucumber-reports","json:target/cucumber.json","junit:target/cucumber.xml"},
        monochrome=true,
        tags = "@createCustomerTest"
)

public class TestRerunner extends AbstractTestNGCucumberTests {
}
