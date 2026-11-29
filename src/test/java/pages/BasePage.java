package pages;

import core.driver.DriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base class for all page objects
 * Holds common, wait-safe interactions. They are protected so that
 * step definitions call business methods of pages instead of raw clicks
 */
public abstract class BasePage {
   private static final Duration TIMEOUT = Duration.ofSeconds(20);

   protected final WebDriver driver;
   protected final WebDriverWait wait;

   protected BasePage() {
       this.driver = DriverManager.getDriver();
       this.wait = new WebDriverWait(driver, TIMEOUT);
       PageFactory.initElements(driver, this);
   }

   public String getTitle() {
       return driver.getTitle();
   }

   protected void navigateTo(String url) {
       driver.get(url);
   }

   protected void scrollTo(WebElement element) {
       ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'})", element);
   }

   protected void click(WebElement element) {
       wait.until(ExpectedConditions.elementToBeClickable(element));
       scrollTo(element);
       element.click();
   }

   protected void type(WebElement element, String text) {
       wait.until(ExpectedConditions.visibilityOf(element));
       element.clear();
       element.sendKeys(text);
   }

   protected String getText(WebElement element) {
       return wait.until(ExpectedConditions.visibilityOf(element)).getText();
   }

   protected boolean isDisplayed(WebElement element) {
       try {
           return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
       } catch (TimeoutException e) {
           return false;
       }
   }

   protected void waitForTitleContains(String text) {
       wait.until(ExpectedConditions.titleContains(text));
   }


}
