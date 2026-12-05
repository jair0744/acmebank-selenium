package com.acmebank;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class LoginAcmeBankTest {


    static final By USUARIO   = By.id("username");
    static final By PASSWORD  = By.id("password");
    static final By BTN_LOGIN = By.id("loginBtn");
    static final By MENSAJE   = By.id("mensaje");

    static WebDriver driver;


    @BeforeAll
    static void configurarDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    @BeforeEach
    void abrirPagina() {
        File html = new File("src/test/resources/login_acmebank.html");
        driver.get(html.toURI().toString());
    }


    @Test
    @Order(1)
    void configuracionYNavegacion() {
        assertTrue(driver.getTitle().contains("ACME Bank"));
    }


    @Test
    @Order(2)
    void escenario1_loginExitoso() {
        driver.findElement(USUARIO).sendKeys("admin");
        driver.findElement(PASSWORD).sendKeys("12345");
        driver.findElement(BTN_LOGIN).click();

        String msg = driver.findElement(MENSAJE).getText();
        assertTrue(msg.contains("Bienvenido, admin"), "Mensaje obtenido: " + msg);
    }

    @Test
    @Order(3)
    void escenario2_credencialesInvalidas() {
        driver.findElement(USUARIO).sendKeys("usuarioMalo");
        driver.findElement(PASSWORD).sendKeys("claveMala");
        driver.findElement(BTN_LOGIN).click();

        String msg = driver.findElement(MENSAJE).getText();
        assertTrue(msg.contains("Credenciales inválidas"), "Mensaje obtenido: " + msg);
    }

    @Test
    @Order(4)
    void escenario3_camposVacios() {
        driver.findElement(BTN_LOGIN).click();

        String msg = driver.findElement(MENSAJE).getText();
        assertTrue(msg.contains("Todos los campos son obligatorios"), "Mensaje obtenido: " + msg);
    }

    @AfterAll
    static void cerrarSesion() {
        driver.quit();
    }
}