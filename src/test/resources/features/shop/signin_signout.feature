@signin
Feature: Customer sign in and sign out
  In order to manage my orders and personal details securely
  As a registered customer
  I want to sign in to and sign out of my account

  Background:
    Given a customer account already exists
    And I am on the Signup Login page
    And the "Login to your account" section is visible

  @smoke @positive
  Scenario: Sign in with valid credentials
    When I log in with my registered email and password
    Then I should be logged in as the registered customer

  @negative
  Scenario Outline: Sign in is refused for wrong credentials
    When I log in with email "<email>" and password "<password>"
    Then I should see the login error "Your email or password is incorrect!"

    # {registered} is replaced with the email of the account created in the Background
    Examples:
      | email                    | password  |
      | {registered}             | wrong1234 |
      | unknown.user@example.com | Test@1234 |

  @negative
  Scenario Outline: Sign in requires an email and a password
    When I log in with email "<email>" and password "<password>"
    Then the login should be blocked by the "<field>" field

    Examples:
      | email        | password  | field    |
      |              | Test@1234 | email    |
      | not-an-email | Test@1234 | email    |
      | {registered} |           | password |

  @smoke @positive
  Scenario: Sign out
    Given I am logged in
    When I click Logout
    Then I should be on the Signup Login page
    And I should not be logged in
