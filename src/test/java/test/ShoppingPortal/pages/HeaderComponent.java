package test.ShoppingPortal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

/** The navigation bar shown on every page. */
public class HeaderComponent extends BasePage {

    private final String baseUrl;
    private final By signupLoginLink = By.cssSelector("a[href='/login']");
    private final By logoutLink = By.cssSelector("a[href='/logout']");
    private final By deleteAccountLink = By.cssSelector("a[href='/delete_account']");
    private final By loggedInAs = By.xpath("//a[contains(., 'Logged in as')]");
    private final By loggedInName = By.xpath("//a[contains(., 'Logged in as')]/b");

    public HeaderComponent(WebDriver driver, String baseUrl, Duration timeout) {
        super(driver, timeout);
        this.baseUrl = baseUrl;
    }

    public boolean isLoggedIn() {
        return isVisible(loggedInAs);
    }

    public boolean isLoggedInNow() {
        return isShownNow(loggedInAs);
    }

    public String getLoggedInName() {
        return text(loggedInName);
    }

    public boolean isSignupLoginLinkVisible() {
        return isVisible(signupLoginLink);
    }

    public void clickLogout() {
        click(logoutLink);
    }

    public void clickDeleteAccount() {
        click(deleteAccountLink);
    }

    public void openDeleteAccount() {
        driver.get(baseUrl + "delete_account");
    }
}
