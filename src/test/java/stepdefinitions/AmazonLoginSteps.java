package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.amazon.HomePage;
import pages.amazon.LoginPage;
import utilities.ConfigReader;

import static utilities.AssertionUtils.*;


public class AmazonLoginSteps {
    private final HomePage homePage;
    private final LoginPage loginPage;

    // Page objects are created and injected by PicoContainer (one instance per scenario)
    public AmazonLoginSteps(HomePage homePage, LoginPage loginPage) {
        this.homePage = homePage;
        this.loginPage = loginPage;
    }

    @Given("the user is on the Amazon home page")
    public void userIsOnHomePage() {
        homePage.open();
        Assertions.assertTrue(homePage.isLogoDisplayed(), "Amazon logo is not displayed");
    }

    @When("the user navigates to the Amazon sign in page")
    public void userNavigatesToSignInPage() {
        homePage.goToSignIn();
        Assertions.assertTrue(loginPage.isLoaded(), "Login page is not loaded");
        Assertions.assertTrue(loginPage.getTitle().toLowerCase().contains("giriş yap"),
                "Unexpected login page title: " + loginPage.getTitle());
    }

    @When("the user continues without entering an email")
    public void userContinuesWithoutEmail() {
        loginPage.continueWithoutEmail();
    }

    @When("the user logs in to Amazon with valid credentials")
    public void userLogsInWithValidCredentials() {
        loginPage.login(ConfigReader.getProperty("amazon.valid.email"),
                ConfigReader.getProperty("amazon.valid.password"));
    }

    @When("the user logs in to Amazon with an empty password")
    public void userLogsInWithEmptyPassword() {
        loginPage.login(ConfigReader.getProperty("amazon.valid.email"), "");
    }

    @When("the user logs in to Amazon with a wrong password")
    public void userLogsInWithWrongPassword() {
        loginPage.login(ConfigReader.getProperty("amazon.valid.email"),
                ConfigReader.getProperty("amazon.invalid.password"));
    }

    @Then("the user should be logged in to Amazon")
    public void userShouldBeLoggedIn() {
        Assertions.assertTrue(homePage.isLogoDisplayed(),
                "Amazon logo is not displayed after login");
    }

    @Then("the email error should contain {string}")
    public void emailErrorShouldContain(String expected) {
        assertContains(expected, loginPage.getEmailMissingMessage());
    }

    @Then("the password error should contain {string}")
    public void passwordErrorShouldContain(String expected) {
        assertContains(expected, loginPage.getPasswordMissingMessage());
    }

    @Then("the login error should contain {string}")
    public void loginErrorShouldContain(String expected) {
        assertContains(expected, loginPage.getAuthErrorMessage());
    }


}
