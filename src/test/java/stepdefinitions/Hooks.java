package stepdefinitions;

import core.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Technical setup/teardown only. Business steps (like navigation)
 * belong in step definitions so they are visible in the feature files.
 */

public class Hooks {

    private static final Logger log = LoggerFactory.getLogger(Hooks.class);

    @Before
    public void logScenarioStart(Scenario scenario) {
        log.info("Starting scenario: {} {}", scenario.getName(), scenario.getSourceTagNames());
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed() && DriverManager.hasDriver()) {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            }
        } catch (Exception e) {
            log.warn("Could not take screenshot for '{}': {}", scenario.getName(), e.getMessage());
        } finally {
            DriverManager.quitDriver();
            log.info("Finished scenario: {} -> {}", scenario.getName(), scenario.getStatus());
        }
    }

}
