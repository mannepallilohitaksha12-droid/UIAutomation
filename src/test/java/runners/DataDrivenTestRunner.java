package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/datadriven",
    glue = {"stepDefinitions", "utils"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/data-driven-report.html",
        "json:target/cucumber-json/data-driven.json"
    },
    monochrome = true,
    dryRun = false
)
public class DataDrivenTestRunner {
}
