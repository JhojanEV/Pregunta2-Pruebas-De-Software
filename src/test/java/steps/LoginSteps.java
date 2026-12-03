package steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginSteps {

    private final WebDriver driver;

    public LoginSteps(GlobalSteps global) {
        this.driver = global.driver;
    }

    @Given("Se navega a la pagina de Login")
    public void navegarPagina() {
        driver.get("file:///C:/Users/PC/Downloads/t2_20261203_4cm3b4nk_six-seven-tu-bb-fiu-fiu/t2/login_acmebank.html");
    }

    //Credenciales válidas
    @When("Se completa el formulario correctamente con el username {string} y el password {string}")
    public void completarFormularioCorrecto(String actualUsername, String actualPassword) {
        driver.findElement(By.id("username")).sendKeys(actualUsername);
        driver.findElement(By.id("password")).sendKeys(actualPassword);
        driver.findElement(By.id("loginBtn")).click();
    }

    @Then("Se verifica que el mensaje es {string}")
    public void verificarMensajeCorrecto(String mensajeEsperado) {
        final var mensajeCorrecto = driver.findElement(By.id("mensaje"));
        Assertions.assertEquals(mensajeEsperado, mensajeCorrecto.getText());
    }

    //Credenciales incorrectas
    @When("Se completa el formulario con el username {string} y el password {string}")
    public void completarFormulario(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("loginBtn")).click();
    }

    @Then("Se verifica que el mensaje de error es {string}")
    public void verificarMensajeError(String mensajeEsperado) {
        final var mensajeError = driver.findElement(By.id("mensaje"));
        Assertions.assertEquals(mensajeEsperado, mensajeError.getText());
    }

    // Credenciales vacias
    @When("Se deja el formulario vacio")
    public void dejarFormularioVacio() {
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("loginBtn")).click();
    }

    @Then("Se verifica que el mensaje de formulario vacio es {string}")
    public void verificarMensajeVacio(String mensajeEsperadoVacio) {
        final var mensajeVacio = driver.findElement(By.id("mensaje"));
        Assertions.assertEquals(mensajeEsperadoVacio, mensajeVacio.getText());
    }


}
