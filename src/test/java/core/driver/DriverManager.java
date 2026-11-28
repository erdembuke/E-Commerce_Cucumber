package core.driver;

import org.openqa.selenium.WebDriver;
import utilities.ConfigReader;

/**
 * Holds one WebDriver per thread, so scenarios can run in parallel
 * without sharing (and breaking) each other's browser
 */
public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
        // Utility class: no instances
    }

    public static WebDriver getDriver() {
        if (DRIVER.get() == null) {
            String browser = ConfigReader.getProperty("browser");
            boolean headless = Boolean.parseBoolean(ConfigReader.getProperty("headless"));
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
                driver.quit();
            } finally {
                DRIVER.remove(); // always clean up, even if quit() throws error
            }
        }
    }

}