Feature: Numeros

  Background: Precondicion
    Given Declaro un par de numeros con valores 5 y 10

  @regression @smoke
  Scenario: Escenario 1
    When obtengo la suma entre ellos
    Then Verifico que la suma sea 15

  @regression
  Scenario: Escenario 2
    When obtengo el producto entre ellos
    Then Verificar que el producto sea 50

  @regression @smoke
  Scenario: Escenario 3
    When obtengo el mayor de ellos
    Then Verifico que el mayor sea 10