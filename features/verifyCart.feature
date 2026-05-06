Feature: Shopping cart functionality
As a customer
I want to add items to the cart
so that I can purchase them later

  Scenario: Add item to cart from product listing
    Given user navigates to product listing through nav bar
    When user adds an item to the cart
    Then added to cart success message should be displayed

  Scenario: View cart after adding an item
    Given user has added an item to the cart
    When user clicks on cart button
    Then cart page should display the added item
