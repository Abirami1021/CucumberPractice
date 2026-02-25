Feature: Login

Scenario: Successful login
  Given I open the browser
  When I open the login page using datatables
  And I enter username and password using datatable
    | username       | password       |
    | standard_user  | secret_sauce   |
  And I click on login button and enter
  Then I should see the home page and further details