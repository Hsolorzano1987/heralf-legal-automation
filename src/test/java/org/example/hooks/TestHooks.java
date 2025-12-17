package org.example.hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.example.drivers.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Hooks de Cucumber - Manejan el ciclo de vida de las pruebas
 * Versión compatible con Cucumber 7.x
 */
public class TestHooks {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
    private static int stepCounter = 0;
    private static int scenarioCounter = 0;
    private static long scenarioStartTime;

    /**
     * Se ejecuta UNA SOLA VEZ al inicio de toda la suite de pruebas
     */
    @BeforeAll
    public static void beforeAll() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚀 INICIANDO SUITE DE PRUEBAS - HERALF LEGAL");
        System.out.println("Fecha/Hora: " + new Date());
        System.out.println("=".repeat(60) + "\n");

        // Crear directorios para reportes y screenshots
        createReportDirectories();
    }

    /**
     * Se ejecuta UNA SOLA VEZ al final de toda la suite de pruebas
     */
    @AfterAll
    public static void afterAll() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🏁 FINALIZANDO SUITE DE PRUEBAS");
        System.out.println("Escenarios ejecutados: " + scenarioCounter);
        System.out.println("Pasos ejecutados: " + stepCounter);
        System.out.println("Fecha/Hora: " + new Date());
        System.out.println("=".repeat(60));

        // Asegurar que el driver se cierra al final
        DriverManager.quitDriver();
    }

    /**
     * Se ejecuta ANTES de CADA escenario
     */
    @Before
    public void beforeScenario(Scenario scenario) {
        scenarioCounter++;
        stepCounter = 0; // Reiniciar contador de pasos por escenario
        scenarioStartTime = System.currentTimeMillis();

        System.out.println("\n" + "-".repeat(50));
        System.out.println("📋 ESCENARIO #" + scenarioCounter + ": " + scenario.getName());
        System.out.println("Tags: " + scenario.getSourceTagNames());
        System.out.println("-".repeat(50));

        // Inicializar driver si no está inicializado
        WebDriver driver = DriverManager.getDriver();
        System.out.println("Driver inicializado: " + driver.getClass().getSimpleName());
    }

    /**
     * Se ejecuta DESPUÉS de CADA escenario
     */
    @After
    public void afterScenario(Scenario scenario) {
        long scenarioEndTime = System.currentTimeMillis();
        long duration = scenarioEndTime - scenarioStartTime;

        System.out.println("\n" + "-".repeat(50));
        System.out.println("📊 RESULTADO ESCENARIO: " + scenario.getName());

        // Determinar estado
        String estado = "PASSED";
        if (scenario.isFailed()) {
            estado = "FAILED";
            System.out.println("❌ ESCENARIO FALLÓ - Tomando screenshot...");
            takeScreenshot(scenario, "FAILED");
        } else {
            System.out.println("✅ ESCENARIO PASÓ");
        }

        System.out.println("Estado: " + estado);
        System.out.println("Duración: " + duration + " ms");
        System.out.println("-".repeat(50));

        // Cerrar y limpiar driver después de cada escenario
        DriverManager.quitDriver();
    }

    /**
     * Se ejecuta ANTES de CADA paso
     */
    @BeforeStep
    public void beforeStep(Scenario scenario) {
        stepCounter++;
        System.out.println("\n  → Ejecutando paso #" + stepCounter);
    }

    /**
     * Se ejecuta DESPUÉS de CADA paso
     */
    @AfterStep
    public void afterStep(Scenario scenario) {
        // Tomar screenshot después de cada paso en modo DEBUG
        if (System.getProperty("debug.screenshots", "false").equals("true")) {
            takeScreenshot(scenario, "STEP_" + stepCounter);
        }

        // Pequeña pausa para ver el flujo (opcional, desactivar en CI/CD)
        if (System.getProperty("slow.mode", "false").equals("true")) {
            try {
                Thread.sleep(500); // 0.5 segundos
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /**
     * Toma un screenshot y lo adjunta al reporte
     */
    private void takeScreenshot(Scenario scenario, String prefix) {
        try {
            WebDriver driver = DriverManager.getDriver();
            if (driver != null) {
                // Tomar screenshot
                TakesScreenshot ts = (TakesScreenshot) driver;
                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

                // Adjuntar al reporte de Cucumber
                scenario.attach(screenshot, "image/png",
                        prefix + "_" + scenario.getName().replace(" ", "_") +
                                "_" + dateFormat.format(new Date()) + ".png");

                System.out.println("📸 Screenshot tomado: " + prefix);
            }
        } catch (Exception e) {
            System.out.println("⚠️ No se pudo tomar screenshot: " + e.getMessage());
        }
    }

    /**
     * Crea los directorios necesarios para reportes
     */
    private static void createReportDirectories() {
        String[] directories = {
                "target/cucumber-reports",
                "target/screenshots",
                "target/logs"
        };

        for (String dir : directories) {
            File directory = new File(dir);
            if (!directory.exists()) {
                boolean created = directory.mkdirs();
                if (created) {
                    System.out.println("📁 Directorio creado: " + dir);
                }
            }
        }
    }
}