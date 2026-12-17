package com.shop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

/** The "Authentication" page: the create-account box on the left and the sign-in box on the right. */
public class AuthenticationPage extends BasePage {

    private final String baseUrl;

    // Create an account
    private final By createEmail = By.id("email_create");
    private final By createButton = By.id("SubmitCreate");
    private final By createError = By.id("create_account_error");

    // Already registered? (sign in)
    private final By loginEmail = By.cssSelector("#login_form #email");
    private final By loginPassword = By.cssSelector("#login_form #passwd");
    private final By loginButton = By.id("SubmitLogin");
    private final By loginError = By.cssSelector("#center_column .alert-danger");

    public AuthenticationPage(WebDriver driver, String baseUrl, Duration timeout) {
        super(driver, timeout);
        this.baseUrl = baseUrl;
    }

    public void open() {
        driver.get(baseUrl + "index.php?controller=authentication&back=my-account");
        visible(loginButton);
    }

    public boolean isDisplayed() {
        return isVisible(loginButton) && isVisible(createButton);
    }

    public void startCreateAccount(String email) {
        type(createEmail, email);
        click(createButton);
    }

    public String getCreateAccountError() {
        return text(createError);
    }

    public void signIn(String email, String password) {
        type(loginEmail, email);
        type(loginPassword, password);
        click(loginButton);
    }

    public String getSignInError() {
        return text(loginError);
    }
}
