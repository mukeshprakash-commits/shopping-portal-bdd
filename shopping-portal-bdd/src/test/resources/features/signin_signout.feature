@signin
Feature: Customer sign in and sign out
  In order to manage my orders and personal details securely
  As a registered customer
  I want to sign in to and sign out of my account

  Background:
    Given a customer account already exists
    And I am on the sign in page

  @smoke @positive
  Scenario: Sign in with valid credentials
    When I sign in with my registered email and password
    Then I should be on the My Account page
    And I should see my name in the header

  @negative
  Scenario Outline: Sign in is refused for invalid credentials
    When I sign in with email "<email>" and password "<password>"
    Then I should see the sign in error "<message>"

    # {registered} is replaced with the email of the account created in the Background
    Examples:
      | email                    | password  | message                    |
      |                          | Test@1234 | An email address required. |
      | not-an-email             | Test@1234 | Invalid email address.     |
      | unknown.user@example.com | Test@1234 | Authentication failed.     |
      | {registered}             |           | Password is required.      |
      | {registered}             | wrong123  | Authentication failed.     |

  @smoke @positive
  Scenario: Sign out
    Given I am signed in
    When I sign out
    Then I should be signed out

  @negative
  Scenario: My Account page is not available after signing out
    Given I am signed in
    When I sign out
    And I try to open the My Account page
    Then I should see the sign in page
