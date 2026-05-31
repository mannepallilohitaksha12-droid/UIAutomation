package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/e2e",
    glue = {"stepDefinitions", "utils"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/e2e-tests-report.html",
        "json:target/cucumber-json/e2e-tests.json"
    },
    monochrome = true,
    dryRun = false
)
public class E2ETestRunner {
}
