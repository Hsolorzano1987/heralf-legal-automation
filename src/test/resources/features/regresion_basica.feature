# language: es

@regresion @smoke
Característica: Pruebas de regresión básica del sitio
  Como tester de HerAlf
  Quiero verificar que las funcionalidades básicas del sitio funcionen
  Para asegurar la calidad antes de cada despliegue

  Escenario: La página principal carga correctamente
    Dado que navego a la página principal de HerAlf
    Cuando la página termina de cargar
    Entonces debo ver el logo de HerAlf
    Y el menú de navegación debe estar visible
    Y la sección de servicios debe estar visible
    Y el footer debe estar visible
    Y no deben haber errores en la consola del navegador

  Escenario: Navegación entre secciones
    Dado que estoy en la página principal
    Cuando hago clic en "Servicios" en el menú
    Entonces debo ser desplazado a la sección de servicios
    Y debo ver los 4 servicios principales

    Cuando hago clic en "Cómo Funciona" en el menú
    Entonces debo ser desplazado a la sección de proceso
    Y debo ver los 4 pasos del proceso

  Escenario: Formulario es accesible desde diferentes puntos
    Dado que estoy en cualquier parte del sitio
    Cuando hago clic en cualquier botón "Solicitar Asesoría Gratuita"
    Entonces debo ser dirigido al formulario de contacto
    Y el formulario debe cargar correctamente

  @responsive
  Escenario: El sitio es responsive en diferentes tamaños
    Dado que estoy en la página principal
    Cuando cambio el tamaño de la ventana a móvil (375px)
    Entonces el menú debe adaptarse correctamente
    Y el contenido debe ser legible
    Y no debe haber superposición de elementos

    Cuando cambio el tamaño a tablet (768px)
    Entonces el layout debe ajustarse apropiadamente
    Y todas las funcionalidades deben seguir trabajando