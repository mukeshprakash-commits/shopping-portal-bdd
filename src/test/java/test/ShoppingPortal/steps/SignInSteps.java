package test.ShoppingPortal.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import test.ShoppingPortal.context.Customer;
import test.ShoppingPortal.context.TestContext;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class SignInSteps {

    private final TestContext context;

    public SignInSteps(TestContext context) {
        this.context = context;
    }

    @Given("I am logged in")
    public void iAmLoggedIn() {
        logInWithRegisteredCredentials();
        assertTrue(context.getHeader().isLoggedIn(), "Login failed");
    }

    @When("I log in with my registered email and password")
    public void logInWithRegisteredCredentials() {
        Customer customer = context.getCustomer();
        context.getLoginSignupPage().logIn(customer.getEmail(), customer.getPassword());
    }

    @When("I log in with email {string} and password {string}")
    public void logInWith(String email, String password) {
        // "{registered}" in the Examples table means "the account from the Background"
        String actualEmail = email.equals("{registered}") ? context.getCustomer().getEmail() : email;
        context.getLoginSignupPage().logIn(actualEmail, password);
    }

    @When("I click Logout")
    public void clickLogout() {
        context.getHeader().clickLogout();
    }

    @Then("I should be logged in as the registered customer")
    public void loggedInAsRegisteredCustomer() {
        assertTrue(context.getHeader().isLoggedIn(), "'Logged in as' is not shown");
        assertEquals(context.getHeader().getLoggedInName(), context.getCustomer().getName());
    }

    @Then("I should see the login error {string}")
    public void loginError(String expected) {
        assertEquals(context.getLoginSignupPage().getLoginError(), expected);
    }

    @Then("the login should be blocked by the {string} field")
    public void loginBlockedBy(String field) {
        String message = context.getLoginSignupPage().getLoginValidationMessage(field);
        System.out.println("Browser validation message for " + field + ": " + message);
        assertFalse(message == null || message.isEmpty(), "Expected a validation message on the " + field + " field");
        assertFalse(context.getHeader().isLoggedInNow(), "User was logged in anyway");
    }
}
