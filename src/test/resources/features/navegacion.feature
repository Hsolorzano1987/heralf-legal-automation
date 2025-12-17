# language: es
# Las features en español usan: # language: es

@navegacion @formulario
Característica: Navegación al formulario de contacto
  Como usuario del sitio HerAlf
  Quiero poder navegar fácilmente al formulario de contacto
  Para solicitar asesoría legal sin dificultades

  Escenario: Acceder al formulario desde el menú de navegación
    Dado que estoy en la página principal de HerAlf
    Cuando hago clic en "Solicitar Asesoría" en el menú de navegación
    Entonces debo ver el formulario de contacto
    Y el formulario debe tener todos los campos visibles

  Escenario: El formulario carga correctamente
    Dado que he navegado al formulario de contacto
    Cuando la página termina de cargar
    Entonces el campo "Nombre Completo" debe estar visible
    Y el campo "Correo Electrónico" debe estar visible
    Y el campo "Número de Contacto" debe estar visible
    Y el dropdown "Tipo de Servicio" debe estar visible
    Y el campo "Descripción" debe estar visible
    Y el checkbox de privacidad debe estar visible
    Y el botón "Enviar Solicitud" debe estar visible

  Escenario: Validar campos obligatorios del formulario
    Dado que estoy en el formulario de contacto
    Cuando intento enviar el formulario sin completar campos obligatorios
    Entonces debo ver mensajes de error indicando campos requeridos
    Y el formulario no debe enviarse exitosamente