package org.example.pages;  // ← Paquete pages que creaste

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * LandingPage - Representa la página principal de HerAlf
 * Usa Page Factory para inicializar elementos web
 */
public class LandingPage {
    // Instancia del navegador
    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor - Inicializa la página y elementos
    public LandingPage(WebDriver driver) {
        this.driver = driver;
        // Wait explícito de 10 segundos
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Inicializa los elementos @FindBy
        PageFactory.initElements(driver, this);
    }

    // URL de tu sitio web (ACTUALIZA ESTA URL CON LA TUYA)
    private static final String BASE_URL = "https://d2lnrrq28ihn77.cloudfront.net";

    // ========== LOCATORS DEL FORMULARIO ==========
    // Usamos @FindBy para mapear elementos web a variables Java

    @FindBy(id = "nombre")  // Busca por id="nombre"
    private WebElement nombreInput;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "telefono")
    private WebElement telefonoInput;

    @FindBy(id = "servicio")
    private WebElement servicioSelect;

    @FindBy(id = "descripcion")
    private WebElement descripcionTextarea;

    @FindBy(id = "privacidad")
    private WebElement privacidadCheckbox;

    @FindBy(css = ".btn-submit")  // Busca por clase CSS
    private WebElement submitButton;

    @FindBy(id = "formMessage")
    private WebElement formMessage;

    // Enlace para ir al formulario
    @FindBy(css = "nav a[href='#formulario']")
    private WebElement solicitarAsesoriaLink;

    // ========== MÉTODOS DE NAVEGACIÓN ==========

    /**
     * Navega a la página principal
     */
    public void navigateTo() {
        driver.get(BASE_URL);
        System.out.println("Navegando a: " + BASE_URL);
    }

    /**
     * Hace scroll hasta el formulario de contacto
     */
    public void goToContactForm() {
        solicitarAsesoriaLink.click();
        // Espera hasta que el campo nombre sea visible
        wait.until(ExpectedConditions.visibilityOf(nombreInput));
        System.out.println("Formulario de contacto visible");
    }

    // ========== MÉTODOS PARA COMPLETAR FORMULARIO ==========

    /**
     * Ingresa nombre en el formulario
     */
    public void enterNombre(String nombre) {
        nombreInput.clear();  // Limpia campo primero
        nombreInput.sendKeys(nombre);
        System.out.println("Nombre ingresado: " + nombre);
    }

    /**
     * Ingresa email en el formulario
     */
    public void enterEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
        System.out.println("Email ingresado: " + email);
    }

    /**
     * Ingresa teléfono en el formulario
     */
    public void enterTelefono(String telefono) {
        telefonoInput.clear();
        telefonoInput.sendKeys(telefono);
        System.out.println("Teléfono ingresado: " + telefono);
    }

    /**
     * Selecciona un servicio del dropdown
     */
    public void selectServicio(String servicio) {
        // Para selects simples, podemos usar sendKeys
        servicioSelect.click();
        servicioSelect.sendKeys(servicio);
        System.out.println("Servicio seleccionado: " + servicio);
    }

    /**
     * Ingresa descripción del caso legal
     */
    public void enterDescripcion(String descripcion) {
        descripcionTextarea.clear();
        descripcionTextarea.sendKeys(descripcion);
        System.out.println("Descripción ingresada (primeros 50 chars): " +
                descripcion.substring(0, Math.min(descripcion.length(), 50)) + "...");
    }

    /**
     * Acepta la política de privacidad
     */
    public void acceptPrivacyPolicy() {
        if (!privacidadCheckbox.isSelected()) {
            privacidadCheckbox.click();
        }
        System.out.println("Política de privacidad aceptada");
    }

    /**
     * Envía el formulario
     */
    public void submitForm() {
        submitButton.click();
        System.out.println("Formulario enviado");
    }

    /**
     * Obtiene el mensaje de confirmación/error del formulario
     */
    public String getFormMessage() {
        // Espera hasta que el mensaje sea visible
        wait.until(ExpectedConditions.visibilityOf(formMessage));
        String message = formMessage.getText();
        System.out.println("Mensaje del formulario: " + message);
        return message;
    }

    /**
     * Verifica si el formulario es visible
     */
    public boolean isFormVisible() {
        boolean visible = nombreInput.isDisplayed() &&
                emailInput.isDisplayed() &&
                submitButton.isDisplayed();
        System.out.println("Formulario visible: " + visible);
        return visible;
    }

    /**
     * Completa todo el formulario en un solo método
     */
    public void completeForm(String nombre, String email, String telefono,
                             String servicio, String descripcion) {
        enterNombre(nombre);
        enterEmail(email);
        enterTelefono(telefono);
        selectServicio(servicio);
        enterDescripcion(descripcion);
        acceptPrivacyPolicy();
    }
}
