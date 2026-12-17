package com.shop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

/** The "My account" page shown after registering or signing in. */
public class MyAccountPage extends BasePage {

    private final String baseUrl;
    private final By heading = By.cssSelector("h1.page-heading");
    private final By welcomeMessage = By.cssSelector("p.info-account");

    public MyAccountPage(WebDriver driver, String baseUrl, Duration timeout) {
        super(driver, timeout);
        this.baseUrl = baseUrl;
    }

    public void open() {
        driver.get(baseUrl + "index.php?controller=my-account");
    }

    public boolean isDisplayed() {
        return isVisible(heading) && text(heading).equalsIgnoreCase("My account");
    }

    public String getWelcomeMessage() {
        return text(welcomeMessage);
    }
}
