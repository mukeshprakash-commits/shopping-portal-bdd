package test.ShoppingPortal.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/shop",
        glue = "test.ShoppingPortal.steps",
        tags = "not @wip",
        plugin = {
                "pretty",
                "html:target/shop-cucumber-report.html",
                "json:target/shop-cucumber-report.json"
        }
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
