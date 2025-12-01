Feature: Compra en la tienda SHOP

  Background:
    Given an actor named "Carlos" is able to browse the web

  Scenario: Agregar una chaqueta para hombre (XL) y mujer (S) y validar precio total
    When the actor opens the home page
    And the actor adds the men's "Men's Tech Shell Full-Zip" size "XL" to the cart
    And the actor adds the ladies' "Green Flex Fleece Zip Hoodie" size "S" to the cart
    Then the actor should see the cart with 2 items and a total amount

  Scenario: Agregar una chaqueta para hombre (L) y mujer (XS) y completar Checkout
    When the actor opens the home page
    And the actor adds the men's "Anvil L/S Crew Neck - Grey" size "L" to the cart
    And the actor adds the ladies' "Green Flex Fleece Zip Hoodie" size "XS" to the cart
    And the actor proceeds to checkout
    Then the actor should complete the checkout process (finalization validated)

  Scenario Outline: Parametrizable desde CSV (ejemplo)
    When the actor opens the home page
    And the actor adds the product "<productName>" size "<size>" to the cart
    Then the actor validates the negative or positive outcome "<expected>"

    Examples:
      | productName                          | size | expected |
      | NonExisting Product That Fails      | M    | negative |
      | Men's Tech Shell Full-Zip           | XL   | positive |
