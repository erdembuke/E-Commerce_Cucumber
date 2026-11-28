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
    private final HomePage homePage;
    private final LoginPage loginPage;

    // Page objects are created and injected by PicoContainer (one instance per scenario)
    public AmazonLogin(HomePage homePage, LoginPage loginPage) {
        this.homePage = homePage;
        this.loginPage = loginPage;
    }

    @Given("Erdem navigates to the amazon website")
    public void erdemNavigatesToTheAmazonWebsite() {
        DriverManager.getDriver().get(ConfigReader.getProperty("amazon.url"));
        loginPage.waitUntilTitleContains("Amazon");
        loginPage.verifyElementDisplayed(homePage.mainLogoTopLeft);
    }

    @When("Erdem clicks to the sign in button and navigates to the amazon login page")
    public void erdemClicksToTheSignInButtonAndNavigatesToTheAmazonLoginPage() {
        loginPage.clickFunction(homePage.loginContainer);
        loginPage.waitUntilVisible(loginPage.inputEmail);
        String title = DriverManager.getDriver().getTitle();
        Assertions.assertTrue(title.toLowerCase().contains("giriş yap"));
    }

    @And("Erdem trying to login without entering email")
    public void erdemTryingToLoginWithoutEnteringEmail() {
        loginPage.clickFunction(loginPage.continueBtn);
    }

    @Then("Erdem should recieve the email missing error message")
    public void erdemShouldRecieveTheEmailMissingErrorMessage() {
        loginPage.verifyContainsTextFunction(loginPage.authErrorMessage, "Cep telefonu numaranızı veya e-postanızı girin");
    }

    @And("Erdem trying to login with valid username and password")
    public void erdemTryingToLoginWithValidUsernameAndPassword() {
        loginPage.loginFunction(ConfigReader.getProperty("amazon.valid.email"), ConfigReader.getProperty("amazon.valid.password"));

    }

    @Then("Erdem should login to the amazon site successfuly")
    public void erdemShouldLoginToTheAmazonSiteSuccessfuly() {
        loginPage.verifyElementDisplayed(homePage.mainLogoTopLeft);
    }

    @And("Erdem trying to login without entering password")
    public void erdemTryingToLoginWithoutEnteringPassword() {
        loginPage.loginFunction(ConfigReader.getProperty("amazon.valid.email"),"");
    }

    @Then("Erdem should recieve please input password error message")
    public void erdemShouldRecievePleaseInputPasswordErrorMessage() {
        loginPage.verifyContainsTextFunction(loginPage.passwordMissingAlert, "Şifrenizi girin");
    }

    @And("Erdem trying to login with valid email but invalid password")
    public void erdemTryingToLoginWithValidEmailButInvalidPassword() {
        loginPage.loginFunction(ConfigReader.getProperty("amazon.valid.email"), ConfigReader.getProperty("amazon.invalid.password"));

    }

    @Then("Erdem should recieve wrong password message")
    public void erdemShouldRecieveWrongPasswordMessage() {
        loginPage.verifyContainsTextFunction(loginPage.authErrorMessage2, "Şifreniz yanlış");
    }
}
