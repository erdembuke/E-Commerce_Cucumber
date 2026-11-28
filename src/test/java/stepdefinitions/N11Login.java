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
    private final N11Page n11Page;

    public N11Login(N11Page n11Page) {
        this.n11Page = n11Page;
    }

    @Given("Erdem navigates to the website")
    public void erdemNavigatesToTheWebsite() {
        DriverManager.getDriver().get(ConfigReader.getProperty("n11.url"));

        // Assertion
        String mainPageTitle = DriverManager.getDriver().getTitle().toLowerCase();
        Assertions.assertTrue(mainPageTitle.contains("n11"));

    }

    @And("Erdem clicks to the sign in button and sees the login page")
    public void erdemClickToTheSignInButtonAndSeesTheLoginPage() {
        n11Page.clickFunction(n11Page.navLoginBtn);

        // Assertion
        String loginPageTitle = DriverManager.getDriver().getTitle().toLowerCase();
        Assertions.assertTrue(loginPageTitle.contains("giriş yap"));

    }

    @When("Erdem fills the inputs with invalid credentials and clicks login")
    public void erdemFillTheInputsWithInvalidCredentials() {
        n11Page.sendKeysFunction(n11Page.inputEmail, ConfigReader.getProperty("n11.invalid.email"));
        n11Page.sendKeysFunction(n11Page.inputPassword, ConfigReader.getProperty("n11.invalid.password"));
        n11Page.clickFunction(n11Page.loginBtn);

    }

    @Then("Erdem should see the error message")
    public void erdemShouldSeeTheErrorMessage() {
        n11Page.verifyContainsTextFunction(n11Page.errorDiv, "E-posta adresi veya şifre hatalı");
    }

    @When("Erdem fills the inputs with valid credentials and clicks login")
    public void erdemFillsTheInputsWithValidCredentialsAndClicksLogin() {
        n11Page.sendKeysFunction(n11Page.inputEmail, ConfigReader.getProperty("n11.valid.email"));
        n11Page.sendKeysFunction(n11Page.inputPassword, ConfigReader.getProperty("n11.valid.password"));
        n11Page.clickFunction(n11Page.loginBtn);
    }

    @Then("Erdem should login successfully")
    public void erdemShouldLoginSuccessfully() {
        n11Page.verifyElementDisplayed(n11Page.navUserAccountImg);
    }
}
