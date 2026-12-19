@login
Feature: Inicio de sesión en CiberEnvíos

  Scenario: Ingreso exitoso
    Given que Ana abre CiberEnvíos
    When inicia sesión con usuario "ana" y contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores" en la pantalla de Inicio

  Scenario Outline: Validaciones del inicio de sesión
    Given que Ana abre CiberEnvíos
    When inicia sesión con usuario "<usuario>" y contraseña "<clave>"
    Then debería ver el mensaje de error "<mensaje>" en el login
    And debería seguir en la pantalla de inicio de sesión

    Examples:
      | usuario | clave       | mensaje                      |
      |         | Cibertec123 | El usuario es obligatorio    |
      | ana     |             | La contraseña es obligatoria |
      | ana     | incorrecta  | Credenciales inválidas       |