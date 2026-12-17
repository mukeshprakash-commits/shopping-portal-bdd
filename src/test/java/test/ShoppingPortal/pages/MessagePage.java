package test.ShoppingPortal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

/** The "ACCOUNT CREATED!" / "ACCOUNT DELETED!" pages with a Continue button. */
public class MessagePage extends BasePage {

    private final By title = By.cssSelector("h2[data-qa='account-created'], h2[data-qa='account-deleted']");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public MessagePage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public String getTitle() {
        return text(title);
    }

    public void clickContinue() {
        click(continueButton);
    }
}
