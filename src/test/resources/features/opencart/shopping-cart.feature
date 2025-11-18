Feature: shopping cart management
  In order to manage my shopping cart
  As a registered user
  I want to be able to add and remove items from my shopping cart

  Background:
    Given the user is logged in

  Scenario Outline: Add and remove an item from the shopping cart
    When the user adds an item "<item>" from the "<category>" category to the shopping cart
    Then the item "<item>" should appear in the shopping cart
    When the user removes the item "<item>" from the shopping cart
    Then the item "<item>" should not appear in the shopping cart
    Examples:
      | category | item                    |
      | Tablets  | Samsung Galaxy Tab 10.1 |
# | Cameras  | Canon EOS 5D            |