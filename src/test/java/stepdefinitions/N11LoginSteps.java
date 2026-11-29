package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.n11.N11Page;
import utilities.ConfigReader;

public class N11LoginSteps {
    private final N11Page n11Page;

    public N11LoginSteps(N11Page n11Page) {
        this.n11Page = n11Page;
    }

    @Given("the user is on the n11 home page")
    public void userIsOnHomePage() {
        n11Page.open();
        String title = n11Page.getTitle().toLowerCase();
        Assertions.assertTrue(title.contains("n11"), "Unexpected home page title: " + title);
    }

    @When("the user navigates to the n11 login page")
    public void userNavigatesToLoginPage() {
        n11Page.goToLogin();
        Assertions.assertTrue(n11Page.isLoginFormDisplayed(), "Login form is not displayed");
    }

    @When("the user logs in to n11 with valid credentials")
    public void userLogsInWithValidCredentials() {
        n11Page.login(ConfigReader.getProperty("n11.valid.email"),
                ConfigReader.getProperty("n11.valid.password"));
    }

    @Then("the user should be logged in to n11")
    public void userShouldBeLoggedIn() {
        Assertions.assertTrue(n11Page.isAccountIconDisplayed(), "Account icon is not displayed after login");
    }
}
