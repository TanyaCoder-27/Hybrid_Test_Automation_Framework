@register
Feature: User Registration

Scenario: Register New User
  Given user is on signup page
  When user enters name and email
  And user completes registration form
  Then account should be created successfully