package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepDefinitions", "utils"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/index.html",
        "json:target/cucumber-json/cucumber.json",
        "junit:target/cucumber-json/cucumber.xml"
    },
    monochrome = true,
    dryRun = false,
    stepNotifications = true
)
public class TestRunner {
}
