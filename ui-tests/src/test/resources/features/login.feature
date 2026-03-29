Feature: Login functionality

Background:
  Given user is on login page

@validLogin
Scenario: Valid Login
  When user enters valid email and password
  Then user should login successfully

@invalidLogin
Scenario: Invalid Login
  When user enters invalid email and password
  Then user should see error message