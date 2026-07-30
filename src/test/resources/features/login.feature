Feature: Login

  Scenario: A standard user can log in
    Given I am on the login page
    When I log in as "standard_user" with password "secret_sauce"
    Then I should see the products page

  Scenario Outline: Login is rejected for invalid credentials
    Given I am on the login page
    When I log in as "<username>" with password "<password>"
    Then I should see the error "<message>"

    Examples:
      | username        | password     | message                                                                   |
      | standard_user   | wrong_pass   | Epic sadface: Username and password do not match any user in this service |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |
      | no_such_user    | secret_sauce | Epic sadface: Username and password do not match any user in this service |
