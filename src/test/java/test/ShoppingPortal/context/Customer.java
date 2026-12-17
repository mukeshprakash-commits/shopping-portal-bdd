package test.ShoppingPortal.context;

/** Test data for the customer used in one scenario. */
public class Customer {

    private String name = "John Tester";
    private String email;
    private String password = "Test@1234";
    private final String firstName = "John";
    private final String lastName = "Tester";
    private final String company = "EPAM Training";
    private final String address = "12 Test Street";
    private final String address2 = "Near Test Park";
    private final String country = "India";
    private final String state = "Tamil Nadu";
    private final String city = "Chennai";
    private final String zipcode = "600001";
    private final String mobileNumber = "9876543210";

    private boolean accountCreated;      // so Hooks knows whether to delete it afterwards

    public static Customer newCustomer() {
        Customer customer = new Customer();
        customer.email = "john.tester." + System.currentTimeMillis() + "@example.com";
        return customer;
    }

    public String getName()         { return name; }
    public String getEmail()        { return email; }
    public String getPassword()     { return password; }
    public String getFirstName()    { return firstName; }
    public String getLastName()     { return lastName; }
    public String getCompany()      { return company; }
    public String getAddress()      { return address; }
    public String getAddress2()     { return address2; }
    public String getCountry()      { return country; }
    public String getState()        { return state; }
    public String getCity()         { return city; }
    public String getZipcode()      { return zipcode; }
    public String getMobileNumber() { return mobileNumber; }

    public boolean isAccountCreated()               { return accountCreated; }
    public void setAccountCreated(boolean created)  { this.accountCreated = created; }
}
