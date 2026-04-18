Feature: Automatizacion Puntos Colombia
  As A web user
  I want to boy some dress products
  To verify the shopping car

  @BuyAProduct
  Scenario: Search products and add it to shopping car
    Given I want to visit PuntosColombia website
    When Selecciono la tienda online por categoria electrodomesticos entonces escojo el primero
    Then Verifico el mensaje Ítem agregado al carrito

