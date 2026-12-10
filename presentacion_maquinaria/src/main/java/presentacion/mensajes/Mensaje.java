package presentacion.mensajes;

/**
 * Los mensajes que ve el asesor. El Control de Aplicación solo dice cuál toca y
 * el Coordinador de Aplicación se lo pasa a la ventana que está a la vista.
 */
public enum Mensaje {

    // Inicio de sesión
    FALTAN_DATOS_SESION("Error de Inicio de Sesión", "Falta capturar: %s."),
    CORREO_SESION_INVALIDO("Error de Inicio de Sesión", "El correo no tiene un formato válido (por ejemplo julianmar12@gmail.com)."),
    CONTRASENIA_CORTA("Error de Inicio de Sesión", "La contraseña debe tener al menos 8 caracteres."),
    CREDENCIALES_INCORRECTAS("Error de Inicio de Sesión", "El correo o la contraseña no son correctos."),
    SESION_INICIADA("Inicio de Sesión", "Inicio de Sesión Exitoso."),
    // Clientes
    TELEFONO_BUSQUEDA_INVALIDO("Búsqueda de Cliente", "Para buscar por teléfono escribe solo números."),
    CLIENTE_NO_ENCONTRADO("Búsqueda de Cliente", "No se encontró ningún cliente con ese dato. Si es nuevo, regístrelo."),
    CLIENTE_SIN_SELECCIONAR("Falla de Registro de Solicitud", "Favor de seleccionar un cliente para realizar el registro de solicitud."),
    FALTAN_DATOS_CLIENTE("Error de Registro", "Falta capturar: %s."),
    FALTA_IDENTIFICACION_ENCARGADO("Error de Registro", "Selecciona el archivo con la identificación del encargado."),
    RFC_INVALIDO("Error de Registro", "El RFC no tiene un formato válido (por ejemplo MARJ8503158A1)."),
    TELEFONO_INVALIDO("Error de Registro", "El teléfono debe tener 10 dígitos."),
    CORREO_CLIENTE_INVALIDO("Error de Registro", "El correo electrónico no tiene un formato válido (por ejemplo julianmar12@gmail.com)."),
    TELEFONO_ENCARGADO_INVALIDO("Error de Registro", "El teléfono del encargado debe tener 10 dígitos."),
    RFC_REPETIDO("Error de Registro", "Ya hay un cliente registrado con ese RFC."),
    EMPRESA_REGISTRADA("Cliente Registrado", "La Empresa ha sido registrada correctamente."),
    CLIENTE_REGISTRADO("Cliente Registrado", "El Cliente ha sido registrado correctamente."),
    // Solicitud
    EQUIPO_NO_ENCONTRADO("Búsqueda", "No hay equipos en el catálogo con ese nombre."),
    EQUIPO_SIN_SELECCIONAR("Advertencia", "Por favor, seleccione un equipo de la tabla."),
    ERROR_NEGOCIO("Error", "%s"),
    FALTAN_DATOS_SOLICITUD("Error de Solicitud", "Falta capturar: %s."),
    FECHAS_SOLICITUD_INVALIDAS("Error de Solicitud", "La fecha final no puede ser anterior a la de inicio."),
    FALTA_EQUIPO_SOLICITUD("Error de Solicitud", "Favor de agregar el equipo que solicita el cliente."),
    SOLICITUD_REGISTRADA("Solicitud Renta", "La Solicitud de Renta ha sido Registrada Correctamente."),
    CONFIRMAR_CANCELAR_SOLICITUD("Cancelación Solicitud", "¿Realmente desea cancelar la solicitud?"),
    FALTA_RAZON_CANCELACION("Error en el Registro de Cancelación", "Favor de describir la razón de su cancelación."),
    CONFIRMAR_REGISTRAR_CANCELACION("Registrar Cancelación", "¿Está seguro de que desea registrar la cancelación?"),
    CANCELACION_REGISTRADA("Solicitud Renta", "Se registró la cancelación de la solicitud %s."),
    // Equipo adecuado
    FALTA_RESPUESTA_CLIENTE("Solicitud de Datos Faltantes", "Captura por lo menos un dato de la respuesta del cliente."),
    NUMERO_INVALIDO_DATOS_FALTANTES("Solicitud de Datos Faltantes", "Escribe un número en «%s» (en %s)."),
    NUMERO_INVALIDO_ANALISIS("Análisis de Requerimiento Técnico", "Escribe un número en «%s» (en %s)."),
    FALTA_CARACTERISTICA("Análisis de Requerimiento Técnico", "Captura por lo menos una característica con número para comparar los equipos."),
    CONFIRMAR_NINGUNO_CUMPLE("Equipos Compatibles", "Con lo capturado, el sistema marcó equipos que sí cumplen.\n¿Registrar de todos modos que ninguno cumple?"),
    FALTA_MOTIVO_EVALUACION("Sin Equipo Compatible", "Escribe el motivo antes de cerrar la evaluación."),
    SIN_EQUIPO_COMPATIBLE("Equipos Compatibles", "Ningún equipo cumple con lo requerido. Usa «Ninguno cumple»."),
    EQUIPOS_IGUALES("Equipos Compatibles", "El equipo recomendado y la alternativa tienen que ser distintos."),
    FALTA_RECOMENDADO("Selección de Accesorios", "Primero hay que elegir el equipo recomendado."),
    EVALUACION_REGISTRADA("Evaluación Técnica", "Evaluación técnica registrada con éxito.\nSolicitud enviada a verificación de inventario."),
    ERROR_REGISTRAR_ACCESORIOS("Selección de Accesorios", "No fue posible registrar los accesorios seleccionados."),
    // Disponibilidad
    UNIDAD_SIN_SELECCIONAR("Verificación de Inventario", "Selecciona una unidad de la tabla."),
    UNIDAD_NO_DISPONIBLE("Verificación de Inventario", "Solo puede seleccionarse una unidad disponible durante todo el periodo."),
    UNIDAD_DISPONIBLE("Verificación de Inventario", "La unidad está disponible: se puede seleccionar."),
    SIN_ALTERNATIVA("Usar la alternativa", "No se eligió un equipo alternativo; se abre Equipos compatibles para elegir otro."),
    FALTAN_FECHAS_PERIODO("Cambiar periodo", "Selecciona la fecha de inicio y la de fin."),
    FECHAS_PERIODO_INVALIDAS("Cambiar periodo", "La fecha de fin no puede ser anterior a la de inicio."),
    // Cotización, requisitos y decisión del cliente
    FALTA_EQUIPO_Y_PERIODO("Cotización", "Primero hay que elegir el equipo recomendado y el periodo."),
    EQUIPO_SIN_TARIFA("Cotización", "El equipo %s no tiene una tarifa registrada."),
    REQUISITOS_PENDIENTES("Requisitos de la renta", "Hay requisitos obligatorios pendientes: la renta no puede continuar."),
    REQUISITOS_VALIDADOS("Requisitos de la renta", "Requisitos validados con éxito.\nLa renta puede continuar a su confirmación."),
    FALTA_MOTIVO_RECHAZO("Motivo del rechazo", "Favor de escribir el motivo del rechazo."),
    UNIDAD_YA_NO_LIBRE("Verificación de condiciones", "La unidad elegida ya no está libre en el periodo: elige otra."),
    FALTA_CONDICION("Verificación de condiciones", "Falta revisar: %s. Marca todas las condiciones para generar la orden."),
    ORDEN_REGISTRADA("Orden de Entrega", "La orden de entrega del folio %s quedó registrada."),
    ORDEN_CORREO_ENVIADO("Orden de Entrega", "La orden %s se mandó al servicio de correo."),
    ORDEN_CORREO_NO_ENVIADO("Orden de Entrega", "La orden %s quedó registrada. No se pudo enviar el correo."),
    // Consulta por folio
    FALTA_FOLIO("Consulta por Folio", "Falta capturar: Folio."),
    FOLIO_NO_ENCONTRADO("Consulta por Folio", "No se encontró ninguna solicitud con el folio %s."),
    SOLICITUD_SIN_ORDEN("Consulta por Folio", "La solicitud %s no tiene orden de entrega. Estado: %s."),
    // Generales
    FALTA_SOLICITUD("Contratación de equipo", "Primero hay que registrar la solicitud de renta."),
    CONFIRMAR_DEJAR_OPERACION("Contratación de equipo", "¿Dejar la operación y volver al menú principal?"),
    // Mantenimiento preventivo (Seleccionar Unidad)
    MANTENIMIENTO_UNIDAD_SIN_SELECCIONAR("Programar mantenimiento preventivo", "Favor de seleccionar una unidad física."),
    MANTENIMIENTO_UNIDAD_OCUPADA("Programar mantenimiento preventivo", "La unidad seleccionada se encuentra ocupada."),
    MANTENIMIENTO_UNIDAD_EN_MANTENIMIENTO("Programar mantenimiento preventivo", "La unidad seleccionada se encuentra en mantenimiento."),
    MANTENIMIENTO_EQUIPO_SIN_SELECCIONAR("Programar mantenimiento preventivo", "Favor de seleccionar un modelo de equipo."),
    MANTENIMIENTO_UNIDAD_NO_DISPONIBLE("Programar mantenimiento preventivo", "La unidad seleccionada no está disponible."),
    // Mantenimiento preventivo (Seleccionar Periodo)
    MANTENIMIENTO_FALTAN_FECHAS("Programar mantenimiento preventivo", "Favor de seleccionar ambas fechas."),
    MANTENIMIENTO_FECHAS_INVALIDAS("Programar mantenimiento preventivo", "La fecha final no puede ser anterior a la inicial."),
    MANTENIMIENTO_FECHA_PASADA("Programar mantenimiento preventivo", "La fecha de inicio no puede ser anterior a la fecha actual."),
    MANTENIMIENTO_PERIODO_NO_DISPONIBLE("Programar mantenimiento preventivo", "La unidad no está disponible durante el periodo seleccionado."),
    MANTENIMIENTO_FALTA_MOTIVO("Programar mantenimiento preventivo", "Favor de ingresar el motivo del mantenimiento."),
    // Mantenimiento preventivo (Resumen Mantenimeinto)
    MANTENIMIENTO_REGISTRADO("Programar mantenimiento preventivo", "El mantenimiento preventivo se ha programado correctamente."),
    MANTENIMIENTO_ERROR_REGISTRO("Programar mantenimiento preventivo", "No fue posible programar el mantenimiento preventivo."),
    // Mantenimiento preventivo (Excepciones)
    ERROR_ProgramarMantenimientoPreventivo_Negocio("Error", "%s");

    private final String titulo;
    private final String texto;

    Mensaje(String titulo, String texto) {
        this.titulo = titulo;
        this.texto = texto;
    }

    public String getTitulo() {
        return titulo;
    }

    // El texto con sus datos en lugar de cada %s
    public String getTexto(Object... datos) {
        return datos.length == 0 ? texto : String.format(texto, datos);
    }
}
