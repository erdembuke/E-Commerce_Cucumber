package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.time.Duration;

public class GWD {
    private static WebDriver driver;

    private GWD() {
        // bu private constructor, siniftan dogrudan nesne olusturulmasını engeller, singleton deseni olarak adlandirilir
    }

    public static WebDriver getDriver() {
        String browser = ConfigReader.getProperty("browser");

        if(driver == null) {

            switch (browser) {
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                case "safari":
                    driver = new SafariDriver();
                    break;
                case "edge":
                    driver = new EdgeDriver();
                    break;
                default:
                    driver = new ChromeDriver();
            }
            driver.manage().window().maximize(); // fullscreen
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); // wait
        }

        return driver;
    }

    public static void closeDriver() {
        if(driver != null) {
            driver.close();
            driver = null;
        }

    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }


}
