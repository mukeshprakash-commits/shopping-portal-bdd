package test.ShoppingPortal.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import test.ShoppingPortal.context.Customer;
import test.ShoppingPortal.context.TestContext;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class RegistrationSteps {

    private final TestContext context;

    public RegistrationSteps(TestContext context) {
        this.context = context;
    }

    @When("I sign up with a new name and email address")
    public void signUpWithNewDetails() {
        Customer customer = Customer.newCustomer();
        context.setCustomer(customer);
        context.getLoginSignupPage().signUp(customer.getName(), customer.getEmail());
    }

    @When("I sign up with the registered email address")
    public void signUpWithRegisteredEmail() {
        Customer customer = context.getCustomer();
        context.getLoginSignupPage().signUp(customer.getName(), customer.getEmail());
    }

    @When("I sign up with name {string} and email {string}")
    public void signUpWith(String name, String email) {
        context.getLoginSignupPage().signUp(name, email);
    }

    @Then("the {string} form should be displayed")
    public void formShouldBeDisplayed(String heading) {
        assertTrue(context.getAccountInformationPage().getHeading().equalsIgnoreCase(heading),
                "Expected heading: " + heading);
    }

    @When("I fill in the account information with valid details")
    public void fillAccountInformation() {
        context.getAccountInformationPage().fillValidDetails(context.getCustomer());
    }

    @When("I leave the {string} field empty")
    public void leaveFieldEmpty(String field) {
        context.getAccountInformationPage().clearField(field);
    }

    @When("I click Create Account")
    public void clickCreateAccount() {
        context.getAccountInformationPage().clickCreateAccount();
    }

    @Then("I should see the message {string}")
    public void shouldSeeMessage(String expected) {
        assertEquals(context.getMessagePage().getTitle(), expected);
        if (expected.equals("ACCOUNT CREATED!")) {
            context.getCustomer().setAccountCreated(true);   // so Hooks deletes it afterwards
        }
    }

    @When("I click Continue")
    public void clickContinue() {
        context.getMessagePage().clickContinue();
    }

    @Then("I should be logged in as the new customer")
    public void loggedInAsNewCustomer() {
        assertTrue(context.getHeader().isLoggedIn(), "'Logged in as' is not shown");
        assertEquals(context.getHeader().getLoggedInName(), context.getCustomer().getName());
    }

    @Then("I should see the signup error {string}")
    public void signupError(String expected) {
        assertEquals(context.getLoginSignupPage().getSignupError(), expected);
    }

    @Then("the signup should be blocked by the {string} field")
    public void signupBlockedBy(String field) {
        String message = context.getLoginSignupPage().getSignupValidationMessage(field);
        System.out.println("Browser validation message for " + field + ": " + message);
        assertFalse(message == null || message.isEmpty(), "Expected a validation message on the " + field + " field");
    }

    @Then("the account creation should be blocked by the {string} field")
    public void accountCreationBlockedBy(String field) {
        String message = context.getAccountInformationPage().getValidationMessage(field);
        System.out.println("Browser validation message for " + field + ": " + message);
        assertFalse(message == null || message.isEmpty(), "Expected a validation message on the " + field + " field");
        assertTrue(context.getAccountInformationPage().isStillDisplayed(), "The form was submitted anyway");
    }
}
