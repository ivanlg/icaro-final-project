Feature: Wish list management
  In order to manage my wish list
  As a registered user
  I want to be able to add and remove items from my wish list

  Background:
    Given the user is logged in

  Scenario Outline: Add and remove an item from the wish list
    When the user adds an item "<item>" from the "<category>" category to the wish list
    Then the item "<item>" should appear in the wish list
    When the user removes the item "<item>" from the wish list
    Then the item "<item>" should not appear in the wish list

    Examples:
      | category | item                    |
      | Tablets  | Samsung Galaxy Tab 10.1 |
      | Cameras  | Canon EOS 5D            |