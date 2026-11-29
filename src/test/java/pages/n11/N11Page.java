package pages.n11;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;
import utilities.ConfigReader;


public class N11Page extends BasePage {

    @FindBy(linkText = "Giriş Yap")
    private WebElement loginLink;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(css = ".tab .login-button")
    private WebElement loginButton;

    @FindBy(className = "error-message")
    private WebElement errorMessage;

    @FindBy(css = "a[title='Hesabım']")
    private WebElement accountIcon;

    public void open() {
        navigateTo(ConfigReader.getProperty("n11.url"));
    }

    public void goToLogin() {
        click(loginLink);
    }

    public boolean isLoginFormDisplayed() {
        return isDisplayed(emailInput);
    }

    public void login(String email, String password) {
        type(emailInput, email);
        click(loginButton);
        type(passwordInput, password);
        click(loginButton);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isAccountIconDisplayed() {
        return isDisplayed(accountIcon);
    }

}
