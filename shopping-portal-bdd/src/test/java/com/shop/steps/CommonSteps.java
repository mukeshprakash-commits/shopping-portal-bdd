package com.shop.steps;

import com.shop.context.Customer;
import com.shop.context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/** Steps used by both features. */
public class CommonSteps {

    private final TestContext context;

    public CommonSteps(TestContext context) {
        this.context = context;
    }

    @Given("I am on the sign in page")
    public void iAmOnTheSignInPage() {
        context.getAuthenticationPage().open();
    }

    @Given("a customer account already exists")
    public void aCustomerAccountAlreadyExists() {
        // Registers a brand-new customer, then signs out, so each scenario has its own account
        Customer customer = Customer.newCustomer();
        context.setCustomer(customer);

        context.getAuthenticationPage().open();
        context.getAuthenticationPage().startCreateAccount(customer.getEmail());
        context.getRegistrationPage().fillValidDetails(customer);
        context.getRegistrationPage().submit();
        assertTrue(context.getMyAccountPage().isDisplayed(), "Setup failed: account was not created");

        context.getHeader().signOut();
    }

    @Then("I should see my name in the header")
    public void iShouldSeeMyNameInTheHeader() {
        assertEquals(context.getHeader().getAccountName(), context.getCustomer().getFullName());
    }

    @Then("I should see the sign in page")
    public void iShouldSeeTheSignInPage() {
        assertTrue(context.getAuthenticationPage().isDisplayed(), "Sign in page is not displayed");
    }
}
