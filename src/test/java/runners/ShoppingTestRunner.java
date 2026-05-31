package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/shopping.feature",
    glue = {"stepDefinitions", "utils"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/shopping-report.html",
        "json:target/cucumber-json/shopping.json"
    },
    monochrome = true,
    dryRun = false
)
public class ShoppingTestRunner {
}
