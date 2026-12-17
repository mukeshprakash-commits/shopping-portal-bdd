package test.ShoppingPortal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

/** The "Signup / Login" page: login form on the left, new-user signup form on the right. */
public class LoginSignupPage extends BasePage {

    private final String baseUrl;

    // Login to your account
    private final By loginHeading = By.cssSelector(".login-form h2");
    private final By loginEmail = By.cssSelector("input[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");
    private final By loginError = By.cssSelector(".login-form p");

    // New User Signup!
    private final By signupHeading = By.cssSelector(".signup-form h2");
    private final By signupName = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmail = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");
    private final By signupError = By.cssSelector(".signup-form p");

    public LoginSignupPage(WebDriver driver, String baseUrl, Duration timeout) {
        super(driver, timeout);
        this.baseUrl = baseUrl;
    }

    public void open() {
        driver.get(baseUrl + "login");
        visible(loginButton);
    }

    public boolean isDisplayed() {
        return driver.getCurrentUrl().contains("/login") && isVisible(loginButton) && isVisible(signupButton);
    }

    public String getSectionHeading(String expected) {
        return text(expected.toLowerCase().contains("signup") ? signupHeading : loginHeading);
    }

    // ---------- signup ----------

    public void signUp(String name, String email) {
        type(signupName, name);
        type(signupEmail, email);
        click(signupButton);
    }

    public String getSignupError() {
        return text(signupError);
    }

    public String getSignupValidationMessage(String field) {
        return validationMessage(field.equalsIgnoreCase("name") ? signupName : signupEmail);
    }

    // ---------- login ----------

    public void logIn(String email, String password) {
        type(loginEmail, email);
        type(loginPassword, password);
        click(loginButton);
    }

    public String getLoginError() {
        return text(loginError);
    }

    public String getLoginValidationMessage(String field) {
        return validationMessage(field.equalsIgnoreCase("email") ? loginEmail : loginPassword);
    }
}
