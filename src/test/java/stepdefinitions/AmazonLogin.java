package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.amazon.HomePage;
import pages.amazon.LoginPage;
import utilities.ConfigReader;
import core.driver.DriverManager;

public class AmazonLogin {
    HomePage hp = new HomePage();
    LoginPage ap = new LoginPage();

    @Given("Erdem navigates to the amazon website")
    public void erdemNavigatesToTheAmazonWebsite() {
        DriverManager.getDriver().get(ConfigReader.getProperty("amazon.url"));
        ap.waitUntilTitleContains("Amazon");
        ap.verifyElementDisplayed(hp.mainLogoTopLeft);
    }

    @When("Erdem clicks to the sign in button and navigates to the amazon login page")
    public void erdemClicksToTheSignInButtonAndNavigatesToTheAmazonLoginPage() {
        ap.clickFunction(hp.loginContainer);
        ap.waitUntilVisible(ap.inputEmail);
        String title = DriverManager.getDriver().getTitle();
        Assertions.assertTrue(title.toLowerCase().contains("giriş yap"));
    }

    @And("Erdem trying to login without entering email")
    public void erdemTryingToLoginWithoutEnteringEmail() {
        ap.clickFunction(ap.continueBtn);
    }

    @Then("Erdem should recieve the email missing error message")
    public void erdemShouldRecieveTheEmailMissingErrorMessage() {
        ap.verifyContainsTextFunction(ap.authErrorMessage, "Cep telefonu numaranızı veya e-postanızı girin");
    }

    @And("Erdem trying to login with valid username and password")
    public void erdemTryingToLoginWithValidUsernameAndPassword() {
        ap.loginFunction(ConfigReader.getProperty("amazon.valid.email"), ConfigReader.getProperty("amazon.valid.password"));

    }

    @Then("Erdem should login to the amazon site successfuly")
    public void erdemShouldLoginToTheAmazonSiteSuccessfuly() {
        ap.verifyElementDisplayed(hp.mainLogoTopLeft);
    }

    @And("Erdem trying to login without entering password")
    public void erdemTryingToLoginWithoutEnteringPassword() {
        ap.loginFunction(ConfigReader.getProperty("amazon.valid.email"),"");
    }

    @Then("Erdem should recieve please input password error message")
    public void erdemShouldRecievePleaseInputPasswordErrorMessage() {
        ap.verifyContainsTextFunction(ap.passwordMissingAlert, "Şifrenizi girin");
    }

    @And("Erdem trying to login with valid email but invalid password")
    public void erdemTryingToLoginWithValidEmailButInvalidPassword() {
        ap.loginFunction(ConfigReader.getProperty("amazon.valid.email"), ConfigReader.getProperty("amazon.invalid.password"));

    }

    @Then("Erdem should recieve wrong password message")
    public void erdemShouldRecieveWrongPasswordMessage() {
        ap.verifyContainsTextFunction(ap.authErrorMessage2, "Şifreniz yanlış");
    }
}
