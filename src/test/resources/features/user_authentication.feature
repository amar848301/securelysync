Feature: User Authentication API
  As a user of the SecurelySync platform
  I want to authenticate using my credentials
  So that I can access the system

  @smoke @authentication
  Scenario: Successful client sign in with valid credentials
    Given I have valid client credentials
    When I send a POST request to "/api/users/clientSignIn" with the credentials
    Then the response status code should be 200
    And the response should contain authentication token

  @negative @authentication
  Scenario: Client sign in with invalid credentials
    Given I have invalid client credentials
    When I send a POST request to "/api/users/clientSignIn" with the credentials
    Then the response status code should be 401
    And the response should contain error message