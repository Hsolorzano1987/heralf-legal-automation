package org.example.utils;  // ← Paquete utils que creaste

import net.datafaker.Faker;
import java.util.Locale;

/**
 * TestDataGenerator - Genera datos de prueba realistas usando DataFaker
 * Usa localización en español para datos regionales apropiados
 */
public class TestDataGenerator {
    // Instancia de Faker con localización en español
    private static Faker faker = new Faker(new Locale("es"));

    // Constructor privado - Clase de utilidad, no se instancia
    private TestDataGenerator() {
        throw new UnsupportedOperationException("Clase de utilidad - no instanciar");
    }

    /**
     * Genera un nombre completo en español
     * Ejemplo: "María González López"
     */
    public static String generateNombre() {
        String nombre = faker.name().fullName();
        System.out.println("Nombre generado: " + nombre);
        return nombre;
    }

    /**
     * Genera un email válido y único
     * Ejemplo: "juan.perez@example.com"
     */
    public static String generateEmail() {
        String email = faker.internet().emailAddress();
        System.out.println("Email generado: " + email);
        return email;
    }

    /**
     * Genera un número de teléfono colombiano válido
     * Ejemplo: "+57 300 123 4567"
     */
    public static String generateTelefono() {
        // Formato colombiano: +57 3XX XXX XXXX
        String telefono = faker.phoneNumber().cellPhone();
        System.out.println("Teléfono generado: " + telefono);
        return telefono;
    }

    /**
     * Genera una descripción realista de un caso legal
     * Ejemplo: "Necesito asesoría para un derecho de petición sobre..."
     */
    public static String generateDescripcion() {
        // Tema legal para hacerlo más realista
        String tema = faker.options().option(
                "derecho de petición",
                "acción de tutela",
                "querella penal",
                "contrato laboral",
                "divorcio",
                "sucesión"
        );

        String descripcion = String.format(
                "Necesito asesoría legal para un caso de %s. %s %s",
                tema,
                faker.lorem().paragraph(1),
                faker.lorem().paragraph(1)
        );

        System.out.println("Descripción generada (tema: " + tema + ")");
        return descripcion;
    }

    /**
     * Genera un caso legal más detallado y específico
     */
    public static String generateCasoLegalDetallado() {
        String[] tiposCaso = {
                "Derecho de Petición por retraso en trámite administrativo",
                "Acción de Tutela por violación del derecho a la salud",
                "Denuncia por incumplimiento de contrato de arrendamiento",
                "Consulta sobre proceso de divorcio por mutuo acuerdo",
                "Reclamación de pensión alimenticia",
                "Asesoría para constitución de empresa SAS"
        };

        String caso = faker.options().option(tiposCaso);
        String detalles = faker.lorem().paragraphs(2).toString().replace("[", "").replace("]", "");

        return caso + ". " + detalles;
    }

    /**
     * Retorna la lista de servicios disponibles en el formulario
     * IMPORTANTE: Estos deben coincidir EXACTAMENTE con las opciones del dropdown
     */
    public static String[] getServiciosDisponibles() {
        return new String[] {
                "Derecho de Petición",
                "Acción de Tutela",
                "Querella o Denuncia",
                "Consultoría Legal",
                "Otro"
        };
    }

    /**
     * Selecciona un servicio aleatorio de la lista disponible
     */
    public static String getRandomServicio() {
        String[] servicios = getServiciosDisponibles();
        String servicio = servicios[faker.random().nextInt(servicios.length)];
        System.out.println("Servicio seleccionado: " + servicio);
        return servicio;
    }

    /**
     * Genera un NIT/RUT colombiano válido (formato básico)
     */
    public static String generateNIT() {
        // Formato: XXX.XXX.XXX-X
        return String.format("%03d.%03d.%03d-%d",
                faker.number().numberBetween(100, 999),
                faker.number().numberBetween(100, 999),
                faker.number().numberBetween(100, 999),
                faker.number().numberBetween(1, 9)
        );
    }

    /**
     * Genera una dirección realista en Colombia
     */
    public static String generateDireccion() {
        return String.format("%s %s #%s-%s, %s, %s",
                faker.address().streetPrefix(),
                faker.address().streetName(),
                faker.address().buildingNumber(),
                faker.address().secondaryAddress(),
                faker.address().city(),
                faker.address().state()
        );
    }

    /**
     * Genera un objeto con todos los datos de prueba para un formulario completo
     */
    public static class FormularioData {
        public String nombre;
        public String email;
        public String telefono;
        public String servicio;
        public String descripcion;

        public FormularioData() {
            this.nombre = generateNombre();
            this.email = generateEmail();
            this.telefono = generateTelefono();
            this.servicio = getRandomServicio();
            this.descripcion = generateCasoLegalDetallado();
        }

        @Override
        public String toString() {
            return String.format(
                    "FormularioData[nombre=%s, email=%s, telefono=%s, servicio=%s]",
                    nombre, email, telefono, servicio
            );
        }
    }

    /**
     * Genera un conjunto completo de datos para el formulario
     */
    public static FormularioData generateFormularioCompleto() {
        FormularioData data = new FormularioData();
        System.out.println("Datos de formulario generados: " + data);
        return data;
    }

    /**
     * Método main para probar la generación de datos
     */
    public static void main(String[] args) {
        System.out.println("=== PRUEBA DE GENERACIÓN DE DATOS ===");
        System.out.println("Nombre: " + generateNombre());
        System.out.println("Email: " + generateEmail());
        System.out.println("Teléfono: " + generateTelefono());
        System.out.println("Servicio: " + getRandomServicio());
        System.out.println("Descripción (corta): " + generateDescripcion().substring(0, 100) + "...");
        System.out.println("Dirección: " + generateDireccion());
        System.out.println("NIT: " + generateNIT());

        FormularioData formulario = generateFormularioCompleto();
        System.out.println("\nFormulario completo generado:");
        System.out.println(formulario);
    }
}
