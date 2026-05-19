package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/features",
        glue = {"Steps"},
        tags = "@Login",
        plugin = {"pretty", "html:target/cucumber-reports.html"},
        monochrome = true,
        publish = true
)

public class runner extends AbstractTestNGCucumberTests {

}