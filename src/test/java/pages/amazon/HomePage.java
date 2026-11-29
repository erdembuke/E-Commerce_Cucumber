package pages.amazon;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;
import utilities.ConfigReader;

public class HomePage extends BasePage {

    @FindBy(id = "nav-logo-sprites")
    private WebElement logo;

    @FindBy(id = "nav-link-accountList")
    private WebElement accountMenu;

    public void open() {
        navigateTo(ConfigReader.getProperty("amazon.url"));
        waitForTitleContains("Amazon"); // passes the bot challenge page before continuing
    }

    public boolean isLogoDisplayed() {
        return isDisplayed(logo);
    }

    public void goToSignIn() {
        click(accountMenu);
    }
}
