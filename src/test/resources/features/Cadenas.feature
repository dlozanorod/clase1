Feature: Cadenas

  @regression
  Scenario: Escenario 1
    Given Se declara el string "Blass Academy"
    When Verifico que la longitud sea 15

  @regression @smoke
  Scenario: Escenario 2
    Given Se declara el string "Blass Academy"
    Then Verifico si el string comienza con "C" & termina con "y"

  @regression
  Scenario: Escenario 3
    Given Se declara el string "Blass Academy"
    Then Verifico que contiene la palabra "Aca"
