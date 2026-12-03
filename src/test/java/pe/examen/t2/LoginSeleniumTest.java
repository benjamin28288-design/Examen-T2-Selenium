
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


    @Test
    void escenario1_loginExitoso() throws InterruptedException {

        driver.findElement(
                org.openqa.selenium.By.id("username")
        ).sendKeys("admin");

        driver.findElement(
                org.openqa.selenium.By.id("password")
        ).sendKeys("12345");

        driver.findElement(
                org.openqa.selenium.By.id("loginBtn")
        ).click();

        String mensaje = driver.findElement(
                org.openqa.selenium.By.id("mensaje")
        ).getText();

        assertEquals("Bienvenido, admin", mensaje);

        System.out.println("Escenario 1: Login exitoso");

        Thread.sleep(5000);
    }

    @Test
    void escenario2_credencialesInvalidas() throws InterruptedException {

        driver.findElement(
                org.openqa.selenium.By.id("username")
        ).sendKeys("usuarioincorrecto");

        driver.findElement(
                org.openqa.selenium.By.id("password")
        ).sendKeys("claveincorrecta");

        driver.findElement(
                org.openqa.selenium.By.id("loginBtn")
        ).click();

        String mensaje = driver.findElement(
                org.openqa.selenium.By.id("mensaje")
        ).getText();

        assertEquals("Credenciales inválidas", mensaje);

        System.out.println("Escenario 2: Credenciales inválidas");

        Thread.sleep(5000);
    }


    @Test
    void escenario3_camposVacios() throws InterruptedException {

        // No ingresar usuario ni contraseña

        driver.findElement(
                org.openqa.selenium.By.id("loginBtn")
        ).click();

        String mensaje = driver.findElement(
                org.openqa.selenium.By.id("mensaje")
        ).getText();

        assertEquals(
                "Todos los campos son obligatorios",
                mensaje
        );

        System.out.println("Escenario 3: Campos vacíos");

        Thread.sleep(5000);
    }

    @AfterEach
    void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
