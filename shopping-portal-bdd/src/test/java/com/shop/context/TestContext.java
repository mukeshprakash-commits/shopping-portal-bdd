package com.shop.context;

import com.shop.driver.DriverFactory;
import com.shop.pages.AuthenticationPage;
import com.shop.pages.HeaderComponent;
import com.shop.pages.MyAccountPage;
import com.shop.pages.RegistrationPage;
import org.openqa.selenium.WebDriver;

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

    private AuthenticationPage authenticationPage;
    private RegistrationPage registrationPage;
    private MyAccountPage myAccountPage;
    private HeaderComponent header;

    private Customer customer;            // the customer this scenario works with

    public TestContext() {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) throw new IllegalStateException("config.properties not found on the classpath");
            config.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read config.properties", e);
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

    public AuthenticationPage getAuthenticationPage() {
        if (authenticationPage == null) authenticationPage = new AuthenticationPage(driver, getBaseUrl(), getTimeout());
        return authenticationPage;
    }

    public RegistrationPage getRegistrationPage() {
        if (registrationPage == null) registrationPage = new RegistrationPage(driver, getTimeout());
        return registrationPage;
    }

    public MyAccountPage getMyAccountPage() {
        if (myAccountPage == null) myAccountPage = new MyAccountPage(driver, getBaseUrl(), getTimeout());
        return myAccountPage;
    }

    public HeaderComponent getHeader() {
        if (header == null) header = new HeaderComponent(driver, getTimeout());
        return header;
    }

    // ---------- scenario data ----------

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}
