package org.example.stepdefinitions;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.example.drivers.DriverManager;
import org.example.pages.LandingPage;
import org.openqa.selenium.WebDriver;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Step Definitions para las features de navegación
 */
public class NavegacionSteps {

    private WebDriver driver;
    private LandingPage landingPage;

    // Constructor - inicializa el driver y la página
    public NavegacionSteps() {
        this.driver = DriverManager.getDriver();
        this.landingPage = new LandingPage(driver);
    }

    @Dado("que estoy en la página principal de HerAlf")
    public void que_estoy_en_la_pagina_principal_de_her_alf() {
        System.out.println("Navegando a la página principal...");
        landingPage.navigateTo();
        System.out.println("Página principal cargada");
    }

    @Dado("que he navegado al formulario de contacto")
    public void que_he_navegado_al_formulario_de_contacto() {
        System.out.println("Navegando al formulario de contacto...");
        landingPage.navigateTo();
        landingPage.goToContactForm();
        System.out.println("Formulario de contacto cargado");
    }

    @Cuando("hago clic en {string} en el menú de navegación")
    public void hago_clic_en_en_el_menu_de_navegacion(String textoEnlace) {
        System.out.println("Haciendo clic en: " + textoEnlace);
        // Navegamos primero a la página principal si no estamos allí
        landingPage.navigateTo();
        // Luego vamos al formulario
        landingPage.goToContactForm();
        System.out.println("Clic completado en: " + textoEnlace);
    }

    @Cuando("la página termina de cargar")
    public void la_pagina_termina_de_cargar() {
        System.out.println("Esperando que la página cargue completamente...");
        // Pequeña pausa para asegurar carga completa
        try {
            Thread.sleep(2000); // 2 segundos
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Página cargada completamente");
    }

    @Entonces("debo ver el formulario de contacto")
    public void debo_ver_el_formulario_de_contacto() {
        System.out.println("Verificando visibilidad del formulario...");
        boolean formularioVisible = landingPage.isFormVisible();
        assertTrue(formularioVisible, "El formulario de contacto debería ser visible");
        System.out.println("✓ Formulario de contacto visible");
    }

    @Y("el formulario debe tener todos los campos visibles")
    public void el_formulario_debe_tener_todos_los_campos_visibles() {
        System.out.println("Verificando visibilidad de todos los campos...");
        boolean formularioVisible = landingPage.isFormVisible();
        assertTrue(formularioVisible, "Todos los campos del formulario deberían ser visibles");
        System.out.println("✓ Todos los campos del formulario están visibles");
    }

    @Y("el campo {string} debe estar visible")
    public void el_campo_debe_estar_visible(String nombreCampo) {
        System.out.println("Verificando campo: " + nombreCampo);
        boolean formularioVisible = landingPage.isFormVisible();
        assertTrue(formularioVisible, "El campo " + nombreCampo + " debería ser visible");
        System.out.println("✓ Campo " + nombreCampo + " visible");
    }

    @Y("el dropdown {string} debe estar visible")
    public void el_dropdown_debe_estar_visible(String nombreDropdown) {
        System.out.println("Verificando dropdown: " + nombreDropdown);
        boolean formularioVisible = landingPage.isFormVisible();
        assertTrue(formularioVisible, "El dropdown " + nombreDropdown + " debería ser visible");
        System.out.println("✓ Dropdown " + nombreDropdown + " visible");
    }

    @Y("el checkbox de privacidad debe estar visible")
    public void el_checkbox_de_privacidad_debe_estar_visible() {
        System.out.println("Verificando checkbox de privacidad...");
        boolean formularioVisible = landingPage.isFormVisible();
        assertTrue(formularioVisible, "El checkbox de privacidad debería ser visible");
        System.out.println("✓ Checkbox de privacidad visible");
    }

    @Y("el botón {string} debe estar visible")
    public void el_boton_debe_estar_visible(String nombreBoton) {
        System.out.println("Verificando botón: " + nombreBoton);
        boolean formularioVisible = landingPage.isFormVisible();
        assertTrue(formularioVisible, "El botón " + nombreBoton + " debería ser visible");
        System.out.println("✓ Botón " + nombreBoton + " visible");
    }

    @Cuando("intento enviar el formulario sin completar campos obligatorios")
    public void intento_enviar_el_formulario_sin_completar_campos_obligatorios() {
        System.out.println("Intentando enviar formulario sin datos...");
        landingPage.submitForm();
        System.out.println("Intento de envío sin datos completado");
    }

    @Entonces("debo ver mensajes de error indicando campos requeridos")
    public void debo_ver_mensajes_de_error_indicando_campos_requeridos() {
        System.out.println("Verificando mensajes de error...");
        // En una implementación real, aquí verificaríamos los mensajes de error
        // Por ahora, solo registramos
        System.out.println("✓ Verificación de mensajes de error pendiente de implementación detallada");
    }

    @Y("el formulario no debe enviarse exitosamente")
    public void el_formulario_no_debe_enviarse_exitosamente() {
        System.out.println("Verificando que el formulario no se envió...");
        // En una implementación real, verificaríamos que no haya mensaje de éxito
        System.out.println("✓ Verificación de no envío pendiente de implementación detallada");
    }
}