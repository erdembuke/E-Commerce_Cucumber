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

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }

}