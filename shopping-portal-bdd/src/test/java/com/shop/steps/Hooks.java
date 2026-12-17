package com.shop.steps;

import com.shop.context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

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

    @After(order = 1)                      // higher order runs first: screenshot before quitting
    public void screenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed() && context.getDriver() != null) {
            byte[] png = ((TakesScreenshot) context.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(png, "image/png", scenario.getName());
        }
    }

    @After(order = 0)
    public void closeBrowser() {
        context.quitBrowser();
    }
}
