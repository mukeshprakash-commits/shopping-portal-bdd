package com.shop.steps;

import com.shop.context.Customer;
import com.shop.context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class SignInSteps {

    private final TestContext context;

    public SignInSteps(TestContext context) {
        this.context = context;
    }

    @Given("I am signed in")
    public void iAmSignedIn() {
        signInWithRegisteredCredentials();
        assertTrue(context.getHeader().isSignedIn(), "Sign in failed");
    }

    @When("I sign in with my registered email and password")
    public void signInWithRegisteredCredentials() {
        Customer customer = context.getCustomer();
        context.getAuthenticationPage().signIn(customer.getEmail(), customer.getPassword());
    }

    @When("I sign in with email {string} and password {string}")
    public void signInWith(String email, String password) {
        // "{registered}" in the Examples table means "the account from the Background"
        String actualEmail = email.equals("{registered}") ? context.getCustomer().getEmail() : email;
        context.getAuthenticationPage().signIn(actualEmail, password);
    }

    @When("I sign out")
    public void iSignOut() {
        context.getHeader().signOut();
    }

    @When("I try to open the My Account page")
    public void tryToOpenMyAccount() {
        context.getMyAccountPage().open();
    }

    @Then("I should be on the My Account page")
    public void shouldBeOnMyAccountPage() {
        assertTrue(context.getMyAccountPage().isDisplayed(), "My Account page is not displayed");
    }

    @Then("I should see the sign in error {string}")
    public void signInError(String expected) {
        String actual = context.getAuthenticationPage().getSignInError();
        assertTrue(actual.contains(expected), "Expected error containing '" + expected + "' but was: " + actual);
    }

    @Then("I should be signed out")
    public void shouldBeSignedOut() {
        assertTrue(context.getHeader().isSignInLinkVisible(), "'Sign in' link is not shown");
        assertFalse(context.getHeader().isSignedIn(), "'Sign out' link is still shown");
    }
}
