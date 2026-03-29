Feature: Cart functionality

  @addToCart
  Scenario: Add product to cart
    Given user is on login page
    And user enters valid email and password
    And user login successfully
    When user navigates to products page
    And user adds a product to cart
    And user navigates to cart
    Then product should be displayed in cart

  @removeFromCart
  Scenario: Remove product from cart
    Given user is on login page
    And user enters valid email and password
    And user login successfully
    When user navigates to products page
    And user adds a product to cart
    And user navigates to cart
    And user removes item from cart
    Then cart should be empty