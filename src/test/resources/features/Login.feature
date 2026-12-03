Feature: Login
  Background: Precondicion
    Given Se navega a la pagina de Login

    Scenario: Credenciales inválidas
      When Se completa el formulario con el username incorrecto y el password incorrecto
      Then Se verifica que el mensaje de error es "Credenciales inválidas"