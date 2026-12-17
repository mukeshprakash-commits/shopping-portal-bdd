package com.shop.steps;

import com.shop.context.Customer;
import com.shop.context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class RegistrationSteps {

    private final TestContext context;

    public RegistrationSteps(TestContext context) {
        this.context = context;
    }

    @When("I start creating an account with a new email address")
    public void startWithNewEmail() {
        Customer customer = Customer.newCustomer();
        context.setCustomer(customer);
        context.getAuthenticationPage().startCreateAccount(customer.getEmail());
        assertTrue(context.getRegistrationPage().isDisplayed(), "Registration form did not open");
        assertEquals(context.getRegistrationPage().getPrefilledEmail(), customer.getEmail());
    }

    @When("I start creating an account with email {string}")
    public void startWithEmail(String email) {
        context.getAuthenticationPage().startCreateAccount(email);
    }

    @When("I start creating an account with the registered email address")
    public void startWithRegisteredEmail() {
        context.getAuthenticationPage().startCreateAccount(context.getCustomer().getEmail());
    }

    @When("I fill in the registration form with valid details")
    public void fillValidDetails() {
        context.getRegistrationPage().fillValidDetails(context.getCustomer());
    }

    @When("I leave the {string} field empty")
    public void leaveFieldEmpty(String field) {
        context.getRegistrationPage().clearField(field);
    }

    @When("I change the password to {string}")
    public void changePassword(String password) {
        context.getCustomer().setPassword(password);
        context.getRegistrationPage().setPassword(password);
    }

    @When("I submit the registration form")
    public void submitRegistration() {
        context.getRegistrationPage().submit();
    }

    @Then("my account should be created")
    public void accountShouldBeCreated() {
        assertTrue(context.getMyAccountPage().isDisplayed(), "My Account page is not displayed");
        assertTrue(context.getHeader().isSignedIn(), "Customer is not signed in after registration");
    }

    @Then("I should see the create account error {string}")
    public void createAccountError(String expected) {
        String actual = context.getAuthenticationPage().getCreateAccountError();
        assertTrue(actual.contains(expected), "Expected error containing '" + expected + "' but was: " + actual);
    }

    @Then("I should see the registration error {string}")
    public void registrationError(String expected) {
        String actual = context.getRegistrationPage().getError();
        assertTrue(actual.contains(expected), "Expected error containing '" + expected + "' but was: " + actual);
    }
}
