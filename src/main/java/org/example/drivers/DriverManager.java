package org.example.drivers;  // ← Este es el paquete que creaste

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import java.time.Duration;

/**
 * DriverManager - Clase que maneja la instancia del navegador
 * Usa el patrón Singleton para asegurar una única instancia de WebDriver
 */
public class DriverManager {
    // Variable estática para la instancia única (Singleton)
    private static WebDriver driver;

    // Constructor privado para prevenir instanciación externa
    private DriverManager() {
        // No se puede instanciar desde fuera
    }

    /**
     * Obtiene la instancia única de WebDriver
     * Si no existe, crea una nueva
     */
    public static WebDriver getDriver() {
        // Si driver es null, significa que es la primera vez que lo llamamos
        if (driver == null) {
            // Lee qué navegador usar (default: chrome)
            String browser = System.getProperty("browser", "chrome").toLowerCase();

            // Configura el navegador según lo especificado
            switch (browser) {
                case "firefox":
                    driver = setupFirefoxDriver();
                    break;
                case "chrome":
                default:  // Si no se especifica o es otra cosa, usa Chrome
                    driver = setupChromeDriver();
                    break;
            }

            // Configuraciones comunes para todos los navegadores
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
        }
        return driver;
    }

    /**
     * Configura ChromeDriver con opciones específicas
     */
    private static WebDriver setupChromeDriver() {
        ChromeOptions options = new ChromeOptions();

        // Opciones de Chrome
        options.addArguments("--start-maximized");  // Maximizar ventana
        options.addArguments("--disable-notifications");  // Desactivar notificaciones
        options.addArguments("--remote-allow-origins=*");  // Permite orígenes remotos

        // Para ejecución en CI/CD (sin interfaz gráfica)
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");  // Modo headless
        }

        // Crea y retorna la instancia de Chrome
        return new ChromeDriver(options);
    }

    /**
     * Configura FirefoxDriver con opciones específicas
     */
    private static WebDriver setupFirefoxDriver() {
        FirefoxOptions options = new FirefoxOptions();

        // Modo headless para Firefox
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless");
        }

        // Crea y retorna la instancia de Firefox
        return new FirefoxDriver(options);
    }

    /**
     * Cierra el navegador y limpia la instancia
     */
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();  // Cierra el navegador
            driver = null;  // Limpia la referencia para poder crear uno nuevo después
        }
    }
}
