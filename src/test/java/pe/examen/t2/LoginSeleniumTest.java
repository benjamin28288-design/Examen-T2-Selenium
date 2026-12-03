
package pe.examen.t2;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.URL;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class LoginSeleniumTest {

    private WebDriver driver;

    @BeforeEach
    void configurarWebDriver() {

        // 1. Inicializar Chrome WebDriver
        driver = new ChromeDriver();

        // 2. Maximizar ventana
        driver.manage().window().maximize();

        // 3. Eliminar todas las cookies
        driver.manage().deleteAllCookies();

        // 4. Configurar espera implícita de 10 segundos
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        // 5. Localizar el HTML original del examen
        URL pagina = getClass()
                .getClassLoader()
                .getResource("login_acmebank.html");

        assertNotNull(pagina, "No se encontró el archivo HTML");

        // 6. Navegar al ejercicio
        driver.get(pagina.toExternalForm());
    }

    @Test
    void verificarConfiguracionWebDriver() throws InterruptedException {

        // Espera fija de 10 segundos solicitada en la guía
        Thread.sleep(10000);

        assertEquals("ACME Bank - Login", driver.getTitle());

        System.out.println("WebDriver configurado correctamente");
        System.out.println("Página: " + driver.getCurrentUrl());
    }

    @AfterEach
    void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
