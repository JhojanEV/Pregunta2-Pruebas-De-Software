package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GlobalSteps {
    WebDriver driver;

    @Before
    public void setup(){
        // Configurar WebDriver para Chrome
        driver = new ChromeDriver();
        // Maximizar ventana
        driver.manage().window().maximize();
        // Eliminar cookies
        driver.manage().deleteAllCookies();
    }

    @After
    public void teardown() {
        // Definir un pimlicit wait de 10 segundos
        try{
            Thread.sleep(10000);
        }catch (InterruptedException interruptedException){}
        // Cerrar sesion
        driver.quit();
    }
}
