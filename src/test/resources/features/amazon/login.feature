@amazon @login @regression
Feature: Amazon Login

  Background:
    Given the user is on the Amazon home page
    And the user navigates to the Amazon sign in page

  # Requires an email OTP, cannot be automated
  @manual
  Scenario: Login with valid credentials
    When the user logs in to Amazon with valid credentials
    Then the user should be logged in to Amazon

  Scenario: Login without an email
    When the user continues without entering an email
    Then the email error should contain "Cep telefonu numaranızı veya e-postanızı girin"

  Scenario: Login with empty password
    When the user logs in to Amazon with an empty password
    Then the password error should contain "Şifrenizi girin"

  @smoke
  Scenario: Login with wrong password
    When the user logs in to Amazon with a wrong password
    Then the login error should contain "Şifreniz yanlış"