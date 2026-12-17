package com.shop.context;

/** The customer used in a scenario. Created fresh for every scenario. */
public class Customer {

    private String firstName = "John";
    private String lastName = "Tester";
    private String email;
    private String password = "Test@1234";

    public static Customer newCustomer() {
        Customer customer = new Customer();
        customer.email = "john.tester." + System.currentTimeMillis() + "@example.com";
        return customer;
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public String getFullName()  { return firstName + " " + lastName; }
    public String getEmail()     { return email; }
    public String getPassword()  { return password; }

    public void setPassword(String password) { this.password = password; }
}
