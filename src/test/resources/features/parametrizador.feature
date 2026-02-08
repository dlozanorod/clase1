Feature: Parametrizados

  Scenario Outline: Escenario 1
    Given Se declara lo valores <x> & <y>
    When Se calcula la suma de los valores
    Then Se compara el resultado con la <suma>
    Examples:
      | x  | y  | suma |
      | 2  | 3  | 5    |
      | 5  | 20 | 25   |
      | 7  | 3  | 12   |
      | 10 | 20 | 30   |
      | 35 | 2  | 37   |

  Scenario Outline: Escenario 2
    Given Se declara una "<cadena>"
    When Se identifica la primera letra
    Then Se verifica que la primera letra sea la "<inicial>"
    Examples:
      | cadena   | inicial |
      | Blass    | B       |
      | Academy  | A       |
      | Rest     | R       |
      | Assured  | A       |
      | Cucumber | C       |