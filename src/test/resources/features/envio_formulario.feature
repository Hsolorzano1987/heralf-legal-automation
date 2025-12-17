# language: es

@formulario @envio @regresion
Característica: Envío del formulario de contacto
  Como cliente potencial de HerAlf
  Quiero poder enviar mi solicitud de asesoría legal
  Para recibir atención personalizada de un abogado

  Antecedentes:
    Dado que estoy en la página principal de HerAlf
    Y he navegado al formulario de contacto

  Escenario: Enviar formulario con datos válidos
    Cuando completo todos los campos del formulario con datos válidos
    Y acepto la política de privacidad
    Y hago clic en "Enviar Solicitud"
    Entonces debo ver un mensaje de confirmación
    Y el formulario debe limpiarse
    Y la solicitud debe registrarse en el sistema

  @datos_aleatorios
  Escenario: Enviar formulario con datos generados aleatoriamente
    Cuando completo el formulario con datos generados automáticamente
    Y acepto la política de privacidad
    Y envío el formulario
    Entonces debo recibir confirmación exitosa
    Y los datos enviados deben ser válidos

  Escenario: Enviar formulario sin aceptar política de privacidad
    Cuando completo todos los campos con datos válidos
    Pero NO acepto la política de privacidad
    Y intento enviar el formulario
    Entonces debo ver un mensaje solicitando aceptar la política
    Y el formulario no debe enviarse

  @campos_invalidos
  Escenario: Validar campos con datos inválidos
    Cuando ingreso un email inválido "email_invalido.com"
    Y ingreso un teléfono inválido "abc123"
    Y intento enviar el formulario
    Entonces debo ver mensajes de error para email inválido
    Y debo ver mensajes de error para teléfono inválido
    Y el formulario no debe enviarse

  Escenario: Enviar formulario múltiples veces
    Dado que he enviado un formulario exitosamente
    Cuando navego nuevamente al formulario
    Y completo con nuevos datos válidos
    Y envío el formulario nuevamente
    Entonces debo recibir una segunda confirmación exitosa
    Y ambas solicitudes deben procesarse independientemente