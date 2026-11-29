package core.driver;

import org.openqa.selenium.WebDriver;
import utilities.ConfigReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Holds one WebDriver per thread, so scenarios can run in parallel
 * without sharing (and breaking) each other's browser
 */
public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final Logger log = LoggerFactory.getLogger(DriverManager.class);

    private DriverManager() {
        // Utility class: no instances
    }

    public static WebDriver getDriver() {
        if (DRIVER.get() == null) {
            String browser = ConfigReader.getProperty("browser");
            boolean headless = Boolean.parseBoolean(ConfigReader.getProperty("headless"));
            log.info("Starting {} (headless={})", browser, headless);
            DRIVER.set(DriverFactory.createDriver(browser, headless));
        }
        return DRIVER.get();
    }

    /**
     * Returns true if a browser is open for the current thread.
     * Unlike getDriver(), this never creates a new browser
     */
    public static boolean hasDriver() {
        return DRIVER.get() != null;
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                log.info("Quitting Browser");
                driver.quit();
            } finally {
                DRIVER.remove(); // always clean up, even if quit() throws error
            }
        }
    }

}