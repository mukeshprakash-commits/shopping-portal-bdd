@registration
Feature: Customer registration
  In order to buy products from the online shopping portal
  As a new visitor
  I want to create a customer account

  Background:
    Given I am on the Signup Login page
    And the "New User Signup!" section is visible

  @smoke @positive
  Scenario: Register a new account with valid details
    When I sign up with a new name and email address
    Then the "ENTER ACCOUNT INFORMATION" form should be displayed
    When I fill in the account information with valid details
    And I click Create Account
    Then I should see the message "ACCOUNT CREATED!"
    When I click Continue
    Then I should be logged in as the new customer

  @negative
  Scenario: Registration is refused for an email that is already registered
    Given a customer account already exists
    And I am on the Signup Login page
    When I sign up with the registered email address
    Then I should see the signup error "Email Address already exist!"

  @negative
  Scenario Outline: Signup requires a name and a valid email address
    When I sign up with name "<name>" and email "<email>"
    Then the signup should be blocked by the "<field>" field
    And I should still be on the Signup Login page

    Examples:
      | name        | email                 | field |
      |             | new.user@example.com  | name  |
      | John Tester |                       | email |
      | John Tester | john.tester           | email |
      | John Tester | john.tester@          | email |

  @negative
  Scenario Outline: Mandatory account information must be filled in
    When I sign up with a new name and email address
    And I fill in the account information with valid details
    But I leave the "<field>" field empty
    And I click Create Account
    Then the account creation should be blocked by the "<field>" field

    Examples:
      | field         |
      | password      |
      | first name    |
      | last name     |
      | address       |
      | state         |
      | city          |
      | zipcode       |
      | mobile number |
