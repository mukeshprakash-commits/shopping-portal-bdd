package com.shop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

/** The header shown on every page: "Sign in" when signed out, name + "Sign out" when signed in. */
public class HeaderComponent extends BasePage {

    private final By signInLink = By.cssSelector("a.login");
    private final By signOutLink = By.cssSelector("a.logout");
    private final By accountName = By.cssSelector("a.account span");

    public HeaderComponent(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public String getAccountName() {
        return text(accountName);
    }

    public boolean isSignedIn() {
        return isVisible(signOutLink);
    }

    public boolean isSignInLinkVisible() {
        return isVisible(signInLink);
    }

    public void signOut() {
        click(signOutLink);
    }
}
