package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.n11.N11Page;
import utilities.ConfigReader;

public class N11Login {
    private final N11Page n11Page;

    public N11Login(N11Page n11Page) {
        this.n11Page = n11Page;
    }

    @Given("Erdem navigates to the website")
    public void erdemNavigatesToTheWebsite() {
        n11Page.open();
        String title = n11Page.getTitle().toLowerCase();
        Assertions.assertTrue(title.contains("n11"),
                "Unexpected home page title: " + title);

    }

    @And("Erdem clicks to the sign in button and sees the login page")
    public void erdemClickToTheSignInButtonAndSeesTheLoginPage() {
        n11Page.goToLogin();
        Assertions.assertTrue(n11Page.isLoginFormDisplayed(),
                "Login form is not displayed");


    }

    @When("Erdem fills the inputs with invalid credentials and clicks login")
    public void erdemFillTheInputsWithInvalidCredentials() {
        n11Page.login(ConfigReader.getProperty("n11.invalid.email"),
                ConfigReader.getProperty("n11.invalid.password"));

    }

    @Then("Erdem should see the error message")
    public void erdemShouldSeeTheErrorMessage() {
        String actual = n11Page.getErrorMessage();
        Assertions.assertTrue(actual.contains("E-posta adresi veya şifre hatalı"),
                "Unexpected Message: " + actual);

    }

    @When("Erdem fills the inputs with valid credentials and clicks login")
    public void erdemFillsTheInputsWithValidCredentialsAndClicksLogin() {
        n11Page.login(ConfigReader.getProperty("n11.valid.email"),
                ConfigReader.getProperty("n11.valid.password"));
    }

    @Then("Erdem should login successfully")
    public void erdemShouldLoginSuccessfully() {
        Assertions.assertTrue(n11Page.isAccountIconDisplayed(),
                "Account icon is not displayed after login");
    }
}
