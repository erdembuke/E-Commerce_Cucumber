# Blocked by Cloudflare bot protection on CI runners (datacenter IPs)
@n11 @login @regression @local-only
Feature: n11 Login

  @smoke
  Scenario: Login with valid credentials
    Given the user is on the n11 home page
    When the user navigates to the n11 login page
    And the user logs in to n11 with valid credentials
    Then the user should be logged in to n11