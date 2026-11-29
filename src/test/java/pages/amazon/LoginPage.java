package pages.amazon;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;

public class LoginPage extends BasePage {

    @FindBy(id = "ap_email_login")
    private WebElement emailInput;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "ap_password")
    private WebElement passwordInput;

    @FindBy(id = "signInSubmit")
    private WebElement signInButton;

    @FindBy(css = "#empty-claim-alert .a-alert-content")
    private WebElement emailMissingMessage;

    @FindBy(id = "auth-password-missing-alert")
    private WebElement passwordMissingMessage;

    @FindBy(css = "#auth-error-message-box .a-alert-content")
    private WebElement authErrorMessage;

    public boolean isLoaded() {
        return isDisplayed(emailInput);
    }

    public void continueWithoutEmail() {
        click(continueButton);
    }

    public void submitEmail(String email) {
        type(emailInput, email);
        click(continueButton);
    }

    public void submitPassword(String password) {
        type(passwordInput, password);
        click(signInButton);
    }

    public void login(String email, String password) {
        submitEmail(email);
        submitPassword(password);
    }

    public String getEmailMissingMessage() {
        return getText(emailMissingMessage);
    }

    public String getPasswordMissingMessage() {
        return getText(passwordMissingMessage);
    }

    public String getAuthErrorMessage() {
        return getText(authErrorMessage);
    }


}
