package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.n11.N11Page;
import utilities.ConfigReader;
import core.driver.DriverManager;

public class N11Login {
    N11Page np = new N11Page();

    @Given("Erdem navigates to the website")
    public void erdemNavigatesToTheWebsite() {
        DriverManager.getDriver().get(ConfigReader.getProperty("n11.url"));

        // Assertion
        String mainPageTitle = DriverManager.getDriver().getTitle().toLowerCase();
        Assertions.assertTrue(mainPageTitle.contains("n11"));

    }

    @And("Erdem clicks to the sign in button and sees the login page")
    public void erdemClickToTheSignInButtonAndSeesTheLoginPage() {
        np.clickFunction(np.navLoginBtn);

        // Assertion
        String loginPageTitle = DriverManager.getDriver().getTitle().toLowerCase();
        Assertions.assertTrue(loginPageTitle.contains("giriş yap"));

    }

    @When("Erdem fills the inputs with invalid credentials and clicks login")
    public void erdemFillTheInputsWithInvalidCredentials() {
        np.sendKeysFunction(np.inputEmail, ConfigReader.getProperty("n11.invalid.email"));
        np.sendKeysFunction(np.inputPassword, ConfigReader.getProperty("n11.invalid.password"));
        np.clickFunction(np.loginBtn);

    }

    @Then("Erdem should see the error message")
    public void erdemShouldSeeTheErrorMessage() {
        np.verifyContainsTextFunction(np.errorDiv, "E-posta adresi veya şifre hatalı");
    }

    @When("Erdem fills the inputs with valid credentials and clicks login")
    public void erdemFillsTheInputsWithValidCredentialsAndClicksLogin() {
        np.sendKeysFunction(np.inputEmail, ConfigReader.getProperty("n11.valid.email"));
        np.sendKeysFunction(np.inputPassword, ConfigReader.getProperty("n11.valid.password"));
        np.clickFunction(np.loginBtn);
    }

    @Then("Erdem should login successfully")
    public void erdemShouldLoginSuccessfully() {
        np.verifyElementDisplayed(np.navUserAccountImg);
    }
}
