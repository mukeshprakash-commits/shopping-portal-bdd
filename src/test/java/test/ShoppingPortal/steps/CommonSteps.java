package test.ShoppingPortal.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import test.ShoppingPortal.context.Customer;
import test.ShoppingPortal.context.TestContext;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

/** Steps used by both features. */
public class CommonSteps {

    private final TestContext context;

    public CommonSteps(TestContext context) {
        this.context = context;
    }

    @Given("I am on the Signup Login page")
    public void iAmOnTheSignupLoginPage() {
        context.getLoginSignupPage().open();
    }

    @Given("the {string} section is visible")
    public void theSectionIsVisible(String heading) {
        assertEquals(context.getLoginSignupPage().getSectionHeading(heading), heading);
    }

    @Given("a customer account already exists")
    public void aCustomerAccountAlreadyExists() {
        // Registers a brand-new customer, then logs out, so each scenario has its own account
        Customer customer = Customer.newCustomer();
        context.setCustomer(customer);

        context.getLoginSignupPage().open();
        context.getLoginSignupPage().signUp(customer.getName(), customer.getEmail());
        context.getAccountInformationPage().fillValidDetails(customer);
        context.getAccountInformationPage().clickCreateAccount();
        assertEquals(context.getMessagePage().getTitle(), "ACCOUNT CREATED!", "Setup failed");
        customer.setAccountCreated(true);

        context.getMessagePage().clickContinue();
        assertTrue(context.getHeader().isLoggedIn(), "Setup failed: not logged in after registration");
        context.getHeader().clickLogout();
    }

    @Then("I should be on the Signup Login page")
    public void iShouldBeOnTheSignupLoginPage() {
        assertTrue(context.getLoginSignupPage().isDisplayed(), "Signup / Login page is not displayed");
    }

    @Then("I should still be on the Signup Login page")
    public void iShouldStillBeOnTheSignupLoginPage() {
        iShouldBeOnTheSignupLoginPage();
    }

    @Then("I should not be logged in")
    public void iShouldNotBeLoggedIn() {
        assertFalse(context.getHeader().isLoggedInNow(), "'Logged in as' is still shown");
        assertTrue(context.getHeader().isSignupLoginLinkVisible(), "'Signup / Login' link is not shown");
    }
}
