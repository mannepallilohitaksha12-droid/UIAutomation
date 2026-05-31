package stepDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import com.microsoft.playwright.Page;
import utils.BrowserFactory;
import utils.ScenarioContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hooks {
    private static final Logger logger = LoggerFactory.getLogger(Hooks.class);
    private ScenarioContext scenarioContext;

    public Hooks(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    /**
     * Execute before each scenario
     */
    @Before
    public void setUp() {
        logger.info("------------ Starting Test Execution ----------");
        Page page = BrowserFactory.initializeBrowser();
        scenarioContext.initialize(page);
        logger.info("Browser initialized successfully");
    }

    /**
     * Execute after each scenario
     */
    @After
    public void tearDown() {
        logger.info("------------ Closing Browser ----------");
        BrowserFactory.closeBrowser();
        logger.info("Test execution completed");
    }
}
