Feature: shopping cart management
  In order to manage my shopping cart
  As a registered user
  I want to be able to add and remove items from my shopping cart

  Background:
    Given the user is logged in

  Scenario Outline: Add and remove an item from the shopping cart
    When the user adds the item "<item>" to the shopping cart
    Then the item "<item>" should appear in the shopping cart
    When the user removes the item "<item>" from the shopping cart
    Then the item "<item>" should not appear in the shopping cart
    Examples:
      | item                |
      | sauce-labs-backpack |