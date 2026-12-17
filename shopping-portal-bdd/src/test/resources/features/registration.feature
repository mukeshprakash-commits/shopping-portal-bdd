@registration
Feature: Customer registration
  In order to buy products from the online shopping portal
  As a new visitor
  I want to create a customer account

  Background:
    Given I am on the sign in page

  @smoke @positive
  Scenario: Register a new account with valid details
    When I start creating an account with a new email address
    And I fill in the registration form with valid details
    And I submit the registration form
    Then my account should be created
    And I should see my name in the header

  @negative
  Scenario Outline: Registration cannot start with an invalid email address
    When I start creating an account with email "<email>"
    Then I should see the create account error "<message>"

    Examples:
      | email       | message                |
      |             | Invalid email address. |
      | john.tester | Invalid email address. |
      | john@       | Invalid email address. |

  @negative
  Scenario: Registration is refused for an email that is already registered
    Given a customer account already exists
    And I am on the sign in page
    When I start creating an account with the registered email address
    Then I should see the create account error "An account using this email address has already been registered"

  @negative
  Scenario Outline: Mandatory registration fields must be filled in
    When I start creating an account with a new email address
    And I fill in the registration form with valid details
    But I leave the "<field>" field empty
    And I submit the registration form
    Then I should see the registration error "<message>"

    Examples:
      | field      | message               |
      | first name | firstname is required |
      | last name  | lastname is required  |
      | password   | passwd is required    |

  @negative
  Scenario: A password shorter than 5 characters is rejected
    When I start creating an account with a new email address
    And I fill in the registration form with valid details
    And I change the password to "abc"
    And I submit the registration form
    Then I should see the registration error "passwd is invalid"
