package test.ShoppingPortal.context;

import org.openqa.selenium.WebDriver;
import test.ShoppingPortal.driver.DriverFactory;
import test.ShoppingPortal.pages.AccountInformationPage;
import test.ShoppingPortal.pages.HeaderComponent;
import test.ShoppingPortal.pages.LoginSignupPage;
import test.ShoppingPortal.pages.MessagePage;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

/**
 * Shared state for ONE scenario.
 *
 * PicoContainer creates a single TestContext per scenario and passes the same
 * instance into the constructor of every step class and the Hooks class that
 * asks for it. That is how steps in different classes share the browser,
 * the page objects and the customer data.
 */
public class TestContext {

    private final Properties config = new Properties();
    private WebDriver driver;

    private LoginSignupPage loginSignupPage;
    private AccountInformationPage accountInformationPage;
    private MessagePage messagePage;
    private HeaderComponent header;

    private Customer customer;

    public TestContext() {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("shop-config.properties")) {
            if (in == null) throw new IllegalStateException("shop-config.properties not found on the classpath");
            config.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read shop-config.properties", e);
        }
    }

    // ---------- browser ----------

    public void startBrowser() {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", config.getProperty("headless", "false")));
        String browser = System.getProperty("browser", config.getProperty("browser", "chrome"));
        driver = DriverFactory.create(browser, headless);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
    }

    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public WebDriver getDriver() { return driver; }

    // ---------- configuration ----------

    public String getBaseUrl() {
        String url = System.getProperty("baseUrl", config.getProperty("baseUrl"));
        return url.endsWith("/") ? url : url + "/";
    }

    public Duration getTimeout() {
        return Duration.ofSeconds(Long.parseLong(config.getProperty("timeoutSeconds", "15")));
    }

    // ---------- page objects (created on first use) ----------

    public LoginSignupPage getLoginSignupPage() {
        if (loginSignupPage == null) loginSignupPage = new LoginSignupPage(driver, getBaseUrl(), getTimeout());
        return loginSignupPage;
    }

    public AccountInformationPage getAccountInformationPage() {
        if (accountInformationPage == null) accountInformationPage = new AccountInformationPage(driver, getTimeout());
        return accountInformationPage;
    }

    public MessagePage getMessagePage() {
        if (messagePage == null) messagePage = new MessagePage(driver, getTimeout());
        return messagePage;
    }

    public HeaderComponent getHeader() {
        if (header == null) header = new HeaderComponent(driver, getBaseUrl(), getTimeout());
        return header;
    }

    // ---------- scenario data ----------

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}
