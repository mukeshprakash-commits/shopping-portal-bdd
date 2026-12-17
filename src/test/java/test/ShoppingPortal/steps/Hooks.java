package test.ShoppingPortal.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import test.ShoppingPortal.context.Customer;
import test.ShoppingPortal.context.TestContext;

public class Hooks {

    private final TestContext context;

    // PicoContainer injects the same TestContext the step classes receive
    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void openBrowser() {
        context.startBrowser();
    }

    // @After hooks run from HIGH order to LOW: screenshot (2) -> delete account (1) -> quit (0)

    @After(order = 2)
    public void screenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed() && context.getDriver() != null) {
            byte[] png = ((TakesScreenshot) context.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(png, "image/png", scenario.getName());
        }
    }

    @After(order = 1)
    public void deleteTestAccount() {
        Customer customer = context.getCustomer();
        if (customer == null || !customer.isAccountCreated() || context.getDriver() == null) {
            return;
        }
        try {
            if (!context.getHeader().isLoggedInNow()) {
                context.getLoginSignupPage().open();
                context.getLoginSignupPage().logIn(customer.getEmail(), customer.getPassword());
            }
            context.getHeader().openDeleteAccount();
        } catch (RuntimeException e) {
            System.out.println("Could not delete test account " + customer.getEmail() + ": " + e.getMessage());
        }
    }

    @After(order = 0)
    public void closeBrowser() {
        context.quitBrowser();
    }
}
