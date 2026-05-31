package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/negative",
    glue = {"stepDefinitions", "utils"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/negative-tests-report.html",
        "json:target/cucumber-json/negative-tests.json"
    },
    monochrome = true,
    dryRun = false
)
public class NegativeTestRunner {
}
