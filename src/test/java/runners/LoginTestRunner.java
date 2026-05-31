package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/login.feature",
    glue = {"stepDefinitions", "utils"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/login-report.html",
        "json:target/cucumber-json/login.json"
    },
    monochrome = true,
    dryRun = false
)
public class LoginTestRunner {
}
