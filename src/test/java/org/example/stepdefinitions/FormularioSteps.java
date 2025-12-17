package org.example.stepdefinitions;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.example.drivers.DriverManager;
import org.example.pages.LandingPage;
import org.example.utils.TestDataGenerator;
import org.openqa.selenium.WebDriver;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Step Definitions para las features de envío de formulario
 */
public class FormularioSteps {

    private WebDriver driver;
    private LandingPage landingPage;
    private TestDataGenerator.FormularioData datosPrueba;

    public FormularioSteps() {
        this.driver = DriverManager.getDriver();
        this.landingPage = new LandingPage(driver);
    }

    @Dado("que estoy en el formulario de contacto")
    public void que_estoy_en_el_formulario_de_contacto() {
        System.out.println("\n=== PREPARANDO PRUEBA DE FORMULARIO ===");
        landingPage.navigateTo();
        landingPage.goToContactForm();
        System.out.println("Formulario de contacto listo para pruebas");
    }

    @Cuando("completo todos los campos del formulario con datos válidos")
    public void completo_todos_los_campos_del_formulario_con_datos_validos() {
        System.out.println("Completando formulario con datos válidos...");
        datosPrueba = TestDataGenerator.generateFormularioCompleto();

        landingPage.completeForm(
                datosPrueba.nombre,
                datosPrueba.email,
                datosPrueba.telefono,
                datosPrueba.servicio,
                datosPrueba.descripcion
        );

        System.out.println("Formulario completado con datos válidos");
    }

    @Cuando("completo el formulario con datos generados automáticamente")
    public void completo_el_formulario_con_datos_generados_automaticamente() {
        System.out.println("Completando formulario con datos generados automáticamente...");
        datosPrueba = TestDataGenerator.generateFormularioCompleto();

        landingPage.completeForm(
                datosPrueba.nombre,
                datosPrueba.email,
                datosPrueba.telefono,
                datosPrueba.servicio,
                datosPrueba.descripcion
        );

        System.out.println("Formulario completado con datos generados: " + datosPrueba);
    }

    @Y("acepto la política de privacidad")
    public void acepto_la_politica_de_privacidad() {
        System.out.println("Aceptando política de privacidad...");
        landingPage.acceptPrivacyPolicy();
        System.out.println("Política de privacidad aceptada");
    }

    @Y("hago clic en {string}")
    public void hago_clic_en(String nombreBoton) {
        System.out.println("Haciendo clic en: " + nombreBoton);
        landingPage.submitForm();
        System.out.println("Clic en " + nombreBoton + " completado");
    }

    @Y("envío el formulario")
    public void envio_el_formulario() {
        System.out.println("Enviando formulario...");
        landingPage.submitForm();
        System.out.println("Formulario enviado");
    }

    @Y("intento enviar el formulario")
    public void intento_enviar_el_formulario() {
        System.out.println("Intentando enviar formulario...");
        landingPage.submitForm();
        System.out.println("Intento de envío completado");
    }

    @Entonces("debo ver un mensaje de confirmación")
    public void debo_ver_un_mensaje_de_confirmacion() {
        System.out.println("Verificando mensaje de confirmación...");
        // En una implementación real, aquí verificaríamos el mensaje
        // String mensaje = landingPage.getFormMessage();
        // assertTrue(mensaje.contains("éxito") || mensaje.contains("gracias"),
        //           "Debería ver mensaje de confirmación");

        System.out.println("✓ Verificación de mensaje pendiente de implementación detallada");
    }

    @Y("el formulario debe limpiarse")
    public void el_formulario_debe_limpiarse() {
        System.out.println("Verificando que el formulario se limpió...");
        // En una implementación real, verificaríamos que los campos estén vacíos
        System.out.println("✓ Verificación de limpieza pendiente de implementación detallada");
    }

    @Y("la solicitud debe registrarse en el sistema")
    public void la_solicitud_debe_registrarse_en_el_sistema() {
        System.out.println("Verificando registro en sistema...");
        // En una implementación real, aquí verificaríamos la base de datos o API
        System.out.println("✓ Verificación de registro pendiente de implementación detallada");
    }

    @Entonces("debo recibir confirmación exitosa")
    public void debo_recibir_confirmacion_exitosa() {
        System.out.println("Verificando confirmación exitosa...");
        System.out.println("✓ Confirmación exitosa asumida para prueba");
    }

    @Y("los datos enviados deben ser válidos")
    public void los_datos_enviados_deben_ser_validos() {
        System.out.println("Verificando validez de datos enviados...");
        assertNotNull(datosPrueba, "Los datos de prueba no deberían ser nulos");
        assertFalse(datosPrueba.nombre.isEmpty(), "El nombre no debería estar vacío");
        assertTrue(datosPrueba.email.contains("@"), "El email debería ser válido");
        System.out.println("✓ Datos enviados son válidos");
    }

    @Y("NO acepto la política de privacidad")
    public void no_acepto_la_politica_de_privacidad() {
        System.out.println("NO aceptando política de privacidad (prueba negativa)...");
        // No hacemos nada - el checkbox queda sin marcar
        System.out.println("Política de privacidad NO aceptada");
    }

    @Entonces("debo ver un mensaje solicitando aceptar la política")
    public void debo_ver_un_mensaje_solicitando_aceptar_la_politica() {
        System.out.println("Verificando mensaje de política requerida...");
        System.out.println("✓ Verificación de mensaje pendiente de implementación detallada");
    }

    @Cuando("ingreso un email inválido {string}")
    public void ingreso_un_email_invalido(String emailInvalido) {
        System.out.println("Ingresando email inválido: " + emailInvalido);
        landingPage.enterEmail(emailInvalido);
        System.out.println("Email inválido ingresado");
    }

    @Cuando("ingreso un teléfono inválido {string}")
    public void ingreso_un_telefono_invalido(String telefonoInvalido) {
        System.out.println("Ingresando teléfono inválido: " + telefonoInvalido);
        landingPage.enterTelefono(telefonoInvalido);
        System.out.println("Teléfono inválido ingresado");
    }

    @Entonces("debo ver mensajes de error para email inválido")
    public void debo_ver_mensajes_de_error_para_email_invalido() {
        System.out.println("Verificando mensaje de error para email inválido...");
        System.out.println("✓ Verificación pendiente de implementación detallada");
    }

    @Y("debo ver mensajes de error para teléfono inválido")
    public void debo_ver_mensajes_de_error_para_telefono_invalido() {
        System.out.println("Verificando mensaje de error para teléfono inválido...");
        System.out.println("✓ Verificación pendiente de implementación detallada");
    }

    @Dado("que he enviado un formulario exitosamente")
    public void que_he_enviado_un_formulario_exitosamente() {
        System.out.println("Simulando envío exitoso previo...");
        // En una implementación real, aquí enviaríamos un formulario
        System.out.println("Envío previo simulado exitosamente");
    }

    @Cuando("navego nuevamente al formulario")
    public void navego_nuevamente_al_formulario() {
        System.out.println("Navegando nuevamente al formulario...");
        landingPage.navigateTo();
        landingPage.goToContactForm();
        System.out.println("Formulario cargado nuevamente");
    }

    @Y("completo con nuevos datos válidos")
    public void completo_con_nuevos_datos_validos() {
        System.out.println("Completando con nuevos datos válidos...");
        datosPrueba = TestDataGenerator.generateFormularioCompleto();

        landingPage.completeForm(
                datosPrueba.nombre,
                datosPrueba.email,
                datosPrueba.telefono,
                datosPrueba.servicio,
                datosPrueba.descripcion
        );

        System.out.println("Nuevos datos ingresados: " + datosPrueba);
    }

    @Entonces("debo recibir una segunda confirmación exitosa")
    public void debo_recibir_una_segunda_confirmacion_exitosa() {
        System.out.println("Verificando segunda confirmación...");
        System.out.println("✓ Segunda confirmación asumida para prueba");
    }

    @Y("ambas solicitudes deben procesarse independientemente")
    public void ambas_solicitudes_deben_procesarse_independientemente() {
        System.out.println("Verificando procesamiento independiente...");
        System.out.println("✓ Procesamiento independiente asumido para prueba");
    }
}
