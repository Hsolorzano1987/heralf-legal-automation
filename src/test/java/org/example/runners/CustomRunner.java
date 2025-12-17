package org.example.runners;

import io.cucumber.junit.platform.engine.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

/**
 * Test Runner personalizable
 * Se puede configurar con parámetros del sistema
 * Útil para CI/CD y ejecuciones específicas
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "org.example")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/cucumber-reports/custom.html, json:target/cucumber-reports/custom.json")
public class CustomRunner {
    /*
     * Este runner usa parámetros del sistema para filtrado:
     *
     * Ejecutar solo pruebas @navegacion:
     *   mvn test -Dcucumber.filter.tags="@navegacion"
     *
     * Ejecutar pruebas @regresion pero NO @datos_aleatorios:
     *   mvn test -Dcucumber.filter.tags="@regresion and not @datos_aleatorios"
     *
     * Ejecutar con navegador Firefox:
     *   mvn test -Dbrowser=firefox
     *
     * Ejecutar en modo headless (sin interfaz gráfica):
     *   mvn test -Dheadless=true
     */
}
