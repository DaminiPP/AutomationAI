Feature: Login on SauceDemo

  Background:
    Given I open the application

  Scenario: Successful login - standard_user
    When I login with username "standard_user" and password "secret_sauce"
    Then I should see the products page

  Scenario: Locked out user should see error
    When I login with username "locked_out_user" and password "secret_sauce"
   # Then I should see an error message

  Scenario Outline: Invalid login attempts
    When I login with username "<username>" and password "<password>"
   # Then I should see an error message

    Examples:
      | username     | password     |
      | invalid_user | invalid_pass |