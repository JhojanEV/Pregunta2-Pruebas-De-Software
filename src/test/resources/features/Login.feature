Feature: Login
  Background: Precondicion
    Given Se navega a la pagina de Login

    Scenario: Credenciales válidas
    When Se completa el formulario correctamente con el username "admin" y el password "12345"
    Then Se verifica que el mensaje es "Bienvenido admin"

    Scenario: Credenciales inválidas
      When Se completa el formulario con el username "holaaaa" y el password "adios"
      Then Se verifica que el mensaje de error es "Credenciales inválidas"

    Scenario: Credenciales vacias
      When Se deja el formulario vacio
      Then Se verifica que el mensaje de formulario vacio es "Todos los campos son obligatorios"
