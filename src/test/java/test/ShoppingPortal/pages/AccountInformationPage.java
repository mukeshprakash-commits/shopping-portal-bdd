package test.ShoppingPortal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import test.ShoppingPortal.context.Customer;

import java.time.Duration;

/** The "ENTER ACCOUNT INFORMATION" form shown after a successful signup. */
public class AccountInformationPage extends BasePage {

    private final By heading = By.xpath("//h2[contains(., 'Enter Account Information') or contains(., 'ENTER ACCOUNT INFORMATION')]");
    private final By titleMr = By.id("id_gender1");
    private final By password = By.cssSelector("input[data-qa='password']");
    private final By days = By.cssSelector("select[data-qa='days']");
    private final By months = By.cssSelector("select[data-qa='months']");
    private final By years = By.cssSelector("select[data-qa='years']");
    private final By newsletter = By.id("newsletter");
    private final By offers = By.id("optin");
    private final By firstName = By.cssSelector("input[data-qa='first_name']");
    private final By lastName = By.cssSelector("input[data-qa='last_name']");
    private final By company = By.cssSelector("input[data-qa='company']");
    private final By address = By.cssSelector("input[data-qa='address']");
    private final By address2 = By.cssSelector("input[data-qa='address2']");
    private final By country = By.cssSelector("select[data-qa='country']");
    private final By state = By.cssSelector("input[data-qa='state']");
    private final By city = By.cssSelector("input[data-qa='city']");
    private final By zipcode = By.cssSelector("input[data-qa='zipcode']");
    private final By mobileNumber = By.cssSelector("input[data-qa='mobile_number']");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    public AccountInformationPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public String getHeading() {
        return text(heading);
    }

    public void fillValidDetails(Customer customer) {
        click(titleMr);
        type(password, customer.getPassword());
        new Select(visible(days)).selectByValue("15");
        new Select(visible(months)).selectByValue("6");
        new Select(visible(years)).selectByValue("1995");
        if (!visible(newsletter).isSelected()) click(newsletter);
        if (!visible(offers).isSelected()) click(offers);
        type(firstName, customer.getFirstName());
        type(lastName, customer.getLastName());
        type(company, customer.getCompany());
        type(address, customer.getAddress());
        type(address2, customer.getAddress2());
        new Select(visible(country)).selectByVisibleText(customer.getCountry());
        type(state, customer.getState());
        type(city, customer.getCity());
        type(zipcode, customer.getZipcode());
        type(mobileNumber, customer.getMobileNumber());
    }

    public void clearField(String field) {
        type(locatorFor(field), "");
    }

    public String getValidationMessage(String field) {
        return validationMessage(locatorFor(field));
    }

    public void clickCreateAccount() {
        click(createAccountButton);
    }

    public boolean isStillDisplayed() {
        return isShownNow(createAccountButton);
    }

    private By locatorFor(String field) {
        switch (field.toLowerCase()) {
            case "password":      return password;
            case "first name":    return firstName;
            case "last name":     return lastName;
            case "address":       return address;
            case "state":         return state;
            case "city":          return city;
            case "zipcode":       return zipcode;
            case "mobile number": return mobileNumber;
            default: throw new IllegalArgumentException("Unknown field: " + field);
        }
    }
}
