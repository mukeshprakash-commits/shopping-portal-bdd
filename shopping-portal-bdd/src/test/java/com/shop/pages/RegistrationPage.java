package com.shop.pages;

import com.shop.context.Customer;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

/** The "Create an account" form shown after entering a new email address. */
public class RegistrationPage extends BasePage {

    private final By form = By.id("account-creation_form");
    private final By titleMr = By.id("id_gender1");
    private final By firstName = By.id("customer_firstname");
    private final By lastName = By.id("customer_lastname");
    private final By email = By.cssSelector("#account-creation_form #email");
    private final By password = By.cssSelector("#account-creation_form #passwd");
    private final By days = By.id("days");
    private final By months = By.id("months");
    private final By years = By.id("years");
    private final By newsletter = By.id("newsletter");
    private final By registerButton = By.id("submitAccount");
    private final By error = By.cssSelector("#center_column .alert-danger");

    // Address section: only present on some versions of the store
    private final By address1 = By.id("address1");
    private final By city = By.id("city");
    private final By state = By.id("id_state");
    private final By postcode = By.id("postcode");
    private final By mobilePhone = By.id("phone_mobile");

    public RegistrationPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public boolean isDisplayed() {
        return isVisible(firstName);
    }

    public String getPrefilledEmail() {
        return visible(email).getAttribute("value");
    }

    public void fillValidDetails(Customer customer) {
        visible(form);
        click(titleMr);
        type(firstName, customer.getFirstName());
        type(lastName, customer.getLastName());
        type(password, customer.getPassword());
        new Select(visible(days)).selectByValue("15");
        new Select(visible(months)).selectByValue("6");
        new Select(visible(years)).selectByValue("1995");

        if (isPresent(newsletter) && !driver.findElement(newsletter).isSelected()) {
            driver.findElement(newsletter).click();
        }

        if (isPresent(address1)) {          // older layout of the store also asks for an address
            type(address1, "12 Test Street");
            type(city, "Testville");
            new Select(visible(state)).selectByIndex(1);
            type(postcode, "12345");
            type(mobilePhone, "9876543210");
        }
    }

    public void clearField(String field) {
        switch (field.toLowerCase()) {
            case "first name": type(firstName, ""); break;
            case "last name":  type(lastName, "");  break;
            case "password":   type(password, "");  break;
            default: throw new IllegalArgumentException("Unknown field: " + field);
        }
    }

    public void setPassword(String newPassword) {
        type(password, newPassword);
    }

    public void submit() {
        click(registerButton);
    }

    public String getError() {
        return text(error);
    }
}
