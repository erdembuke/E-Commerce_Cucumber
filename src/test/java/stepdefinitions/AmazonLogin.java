package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.amazon.HomePage;
import pages.amazon.LoginPage;
import utilities.ConfigReader;


public class AmazonLogin {
    private final HomePage homePage;
    private final LoginPage loginPage;

    // Page objects are created and injected by PicoContainer (one instance per scenario)
    public AmazonLogin(HomePage homePage, LoginPage loginPage) {
        this.homePage = homePage;
        this.loginPage = loginPage;
    }

    @Given("Erdem navigates to the amazon website")
    public void erdemNavigatesToTheAmazonWebsite() {
        homePage.open();
        Assertions.assertTrue(homePage.isLogoDisplayed(), "Amazon logo is not displayed");
    }

    @When("Erdem clicks to the sign in button and navigates to the amazon login page")
    public void erdemClicksToTheSignInButtonAndNavigatesToTheAmazonLoginPage() {
         homePage.goToSingIn();
         Assertions.assertTrue(loginPage.isLoaded(), "Login page is not loaded");
         Assertions.assertTrue(loginPage.getTitle().toLowerCase().contains("giriş yap"),
                 "Unexpected login page title: " + loginPage.getTitle());
    }

    @And("Erdem trying to login without entering email")
    public void erdemTryingToLoginWithoutEnteringEmail() {
        loginPage.continueWithoutEmail();
    }

    @Then("Erdem should recieve the email missing error message")
    public void erdemShouldRecieveTheEmailMissingErrorMessage() {
        String actual = loginPage.getEmailMissingMessage();
        Assertions.assertTrue(actual.contains("Cep telefonu numaranızı veya e-postanızı girin"),
                "Unexpected Message: " + actual);

    }

    @And("Erdem trying to login with valid username and password")
    public void erdemTryingToLoginWithValidUsernameAndPassword() {
        loginPage.login(ConfigReader.getProperty("amazon.valid.email"),
                ConfigReader.getProperty("amazon.valid.password"));
    }

    @Then("Erdem should login to the amazon site successfuly")
    public void erdemShouldLoginToTheAmazonSiteSuccessfuly() {
        Assertions.assertTrue(homePage.isLogoDisplayed(), "Amazon logo is not displayed after login");

    }

    @And("Erdem trying to login without entering password")
    public void erdemTryingToLoginWithoutEnteringPassword() {
        loginPage.login(ConfigReader.getProperty("amazon.valid.email"), "");
    }

    @Then("Erdem should recieve please input password error message")
    public void erdemShouldRecievePleaseInputPasswordErrorMessage() {
        String actual = loginPage.getPasswordMissingMessage();
        Assertions.assertTrue(actual.contains("Şifrenizi girin"),
                "Unexpected Message: " + actual);
    }

    @And("Erdem trying to login with valid email but invalid password")
    public void erdemTryingToLoginWithValidEmailButInvalidPassword() {
        loginPage.login(ConfigReader.getProperty("amazon.valid.email"),
                ConfigReader.getProperty("amazon.invalid.password"));


    }

    @Then("Erdem should recieve wrong password message")
    public void erdemShouldRecieveWrongPasswordMessage() {
        String actual = loginPage.getAuthErrorMessage();
        Assertions.assertTrue(actual.contains("Şifreniz yanlış"),
                "Unexpected Message: " + actual);
    }
}
