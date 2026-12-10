/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import dominio.AccesorioEntidad;
import dominio.CancelacionEntidad;
import dominio.ClienteEmpresaEntidad;
import dominio.ClienteEntidad;
import dominio.ContratacionRentaEntidad;
import dominio.CotizacionEntidad;
import dominio.DecisionClienteEntidad;
import dominio.DetalleDanioEntidad;
import dominio.EquipoEntidad;
import dominio.EvaluacionTecnicaEntidad;
import dominio.MantenimientoEntidad;
import dominio.OcupacionUnidadEntidad;
import dominio.OrdenEntregaEntidad;
import dominio.RegistroDanioEntidad;
import dominio.SolicitudRentaEntidad;
import dominio.TrabajoMantenimientoEntidad;
import dominio.UnidadFisicaEntidad;
import java.text.Normalizer;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Almacén temporal en memoria. Hay una sola instancia para toda la aplicación.
 */
public class AlmacenTemporal implements IAlmacenTemporal {

    private static final double POTENCIA_CASO_BASE = 120.0;
    private static final double PESO_CASO_BASE = 22.0;
    private static final double ANCHO_CASO_BASE = 4.20;
    private static final double PROFUNDIDAD_CASO_BASE = 3.50;
    private static final double TARIFA_EXCAVADORA = 1500.0;
    private static final double DEPOSITO_EXCAVADORA = 3200.0;

    private static AlmacenTemporal instancia;

    private final List<ClienteEntidad> clientes = new ArrayList<>();
    private final List<EquipoEntidad> catalogoEquipos = new ArrayList<>();
    private final List<UnidadFisicaEntidad> unidades = new ArrayList<>();
    private final Map<Long, Long> equipoDeUnidad = new LinkedHashMap<>();
    private final Map<String, SolicitudRentaEntidad> solicitudes = new LinkedHashMap<>();
    private final List<CancelacionEntidad> cancelaciones = new ArrayList<>();
    private final Map<String, EvaluacionTecnicaEntidad> evaluaciones = new LinkedHashMap<>();
    private final Map<String, CotizacionEntidad> cotizaciones = new LinkedHashMap<>();
    private final Map<String, DecisionClienteEntidad> decisiones = new LinkedHashMap<>();
    private final Map<Long, ContratacionRentaEntidad> contrataciones = new LinkedHashMap<>();
    private final Map<String, OrdenEntregaEntidad> rechazos = new LinkedHashMap<>();
    private final Map<Long, RegistroDanioEntidad> reportes = new LinkedHashMap<>();
    private final Map<Long, DetalleDanioEntidad> danos = new LinkedHashMap<>();
    private final Map<Long, MantenimientoEntidad> mantenimientos = new LinkedHashMap<>();
    private final Map<Long, TrabajoMantenimientoEntidad> trabajos = new LinkedHashMap<>();
    private long siguienteSolicitud = 1;
    private long siguienteCotizacion = 1;
    private long siguienteContratacion = 1;
    private long siguienteOrden = 1;

    private AlmacenTemporal() {
        cargarClientes();
        cargarCatalogo();
        cargarUnidades();
        cargarDanos();
    }

    public static synchronized AlmacenTemporal getInstance() {
        if (instancia == null) {
            instancia = new AlmacenTemporal();
        }
        return instancia;
    }

    // ---------------------------------------------------------------- datos del escenario
    private void cargarClientes() {
        clientes.add(new ClienteEntidad(1L, "Julián Martínez García", "MARJ8503158A1", "6449876543", "julianmar12@gmail.com", "Particular"));
        ClienteEmpresaEntidad empresa = new ClienteEmpresaEntidad();
        empresa.setIdCliente(2L);
        empresa.setNombre("Constructora del Norte S.A. de C.V.");
        empresa.setRfc("CNO081015H99");
        empresa.setTelefono("6445551234");
        empresa.setCorreo("contacto@constructoranorte.com");
        empresa.setTipoCliente("Empresa");
        empresa.setNombreEncargadoEmpresa("Ing. Carlos Alberto Sánchez");
        empresa.setPuestoEncargadoEmpresa("Gerente de Operaciones");
        empresa.setTelefonoEncargadoEmpresa("6445559876");
        clientes.add(empresa);
        clientes.add(new ClienteEntidad(3L, "María Fernanda López", "LOMF920410H12", "6447654321", "mafe@correo.com", "Particular"));
    }

    private void cargarCatalogo() {
        catalogoEquipos.add(new EquipoEntidad(1L, "JCB", "Retroexcavadora JCB", 109.0, null, null, null, null, new ArrayList<>()));
        catalogoEquipos.add(excavadora(2L, "Excavadora CAT 320"));
        catalogoEquipos.add(excavadora(3L, "Excavadora CAT 336"));
    }

    private EquipoEntidad excavadora(Long id, String modelo) {
        EquipoEntidad equipo = new EquipoEntidad(id, "CAT", modelo, POTENCIA_CASO_BASE, PESO_CASO_BASE,
                ANCHO_CASO_BASE, PROFUNDIDAD_CASO_BASE, TARIFA_EXCAVADORA, accesoriosExcavadora());
        equipo.setDepositoGarantia(DEPOSITO_EXCAVADORA);
        return equipo;
    }

    private List<AccesorioEntidad> accesoriosExcavadora() {
        List<AccesorioEntidad> accesorios = new ArrayList<>();
        accesorios.add(new AccesorioEntidad(1L, "Kit de señalización", "Indispensable", 300.0, true));
        accesorios.add(new AccesorioEntidad(2L, "Cucharón adicional 1.20 m", "Opcional", 200.0, false));
        return accesorios;
    }

    // Tres unidades por equipo, como en el escenario: la 1 libre, la 2 en mantenimiento y la 3 rentada del 13 al 15
    private void cargarUnidades() {
        String[][] numeros = {{"J-001", "J-002", "J-003"}, {"M-001", "M-002", "M-003"}, {"N-001", "N-002", "N-003"}};
        long id = 1;
        for (int e = 0; e < numeros.length; e++) {
            Long idEquipo = (long) (e + 1);
            agregarUnidad(id++, idEquipo, numeros[e][0], "Disponible", null);
            agregarUnidad(id++, idEquipo, numeros[e][1], "En mantenimiento",
                    ocupacion(LocalDate.of(2026, 9, 10), LocalDate.of(2026, 9, 15), "Mantenimiento preventivo", "En curso"));
            agregarUnidad(id++, idEquipo, numeros[e][2], "Ocupada",
                    ocupacion(LocalDate.of(2026, 9, 13), LocalDate.of(2026, 9, 15), "Renta", "Confirmada"));
        }
    }

    // CU-02: la M-001 regresó de su renta con los daños del reporte (CU-06) y la M-003 está rentada ahora
    private void cargarDanos() {
        UnidadFisicaEntidad m001 = buscarUnidadPorId(4L);
        m001.setEstadoUnidad("Fuera de servicio");
        reportes.put(1L, new RegistroDanioEntidad(1L, m001.getIdUnidad(), "Pendiente"));
        agregarDano(1L, "Fuga en cilindro hidráulico", "Alto");
        agregarDano(2L, "Desgaste de dientes del cucharón", "Intermedio");
        agregarDano(3L, "Fisura en el brazo", "Alto");
        agregarDano(4L, "Holgura en los pasadores", "Intermedio");
        agregarDano(5L, "Abolladura en el contrapeso", "Bajo");
        LocalDate hoy = LocalDate.now();
        buscarUnidadPorId(6L).getOcupaciones().add(ocupacion(hoy.minusDays(2), hoy.plusDays(3), "Renta", "Confirmada"));
    }

    private void agregarDano(Long id, String descripcion, String gravedad) {
        danos.put(id, new DetalleDanioEntidad(id, 1L, descripcion, gravedad, false));
    }

    private OcupacionUnidadEntidad ocupacion(LocalDate inicio, LocalDate fin, String motivo, String estado) {
        OcupacionUnidadEntidad ocupacion = new OcupacionUnidadEntidad();
        ocupacion.setFechaInicio(inicio);
        ocupacion.setFechaFin(fin);
        ocupacion.setMotivoOcupacion(motivo);
        ocupacion.setEstadoOcupacion(estado);
        return ocupacion;
    }

    private void agregarUnidad(Long id, Long idEquipo, String numero, String estado, OcupacionUnidadEntidad ocupacion) {
        UnidadFisicaEntidad unidad = new UnidadFisicaEntidad();
        unidad.setIdUnidad(id);
        unidad.setNumeroEconomico(numero);
        unidad.setEstadoUnidad(estado);
        unidad.setOcupaciones(new ArrayList<>());
        if (ocupacion != null) {
            unidad.getOcupaciones().add(ocupacion);
        }
        unidades.add(unidad);
        equipoDeUnidad.put(id, idEquipo);
    }

    // ---------------------------------------------------------------- clientes
    @Override
    public List<ClienteEntidad> obtenerClientes() {
        return new ArrayList<>(clientes);
    }

    @Override
    public ClienteEntidad buscarClientePorRfc(String rfc) {
        String buscado = rfc == null ? "" : rfc.trim();
        for (ClienteEntidad cliente : clientes) {
            if (cliente.getRfc() != null && cliente.getRfc().equalsIgnoreCase(buscado)) {
                return cliente;
            }
        }
        return null;
    }

    @Override
    public ClienteEntidad registrarCliente(ClienteEntidad cliente) {
        long mayor = 0;
        for (ClienteEntidad c : clientes) {
            mayor = Math.max(mayor, c.getIdCliente() == null ? 0 : c.getIdCliente());
        }
        cliente.setIdCliente(mayor + 1);
        clientes.add(cliente);
        return cliente;
    }

    // ---------------------------------------------------------------- equipos y unidades
    @Override
    public List<EquipoEntidad> obtenerCatalogoEquipo() {
        return new ArrayList<>(catalogoEquipos);
    }

    @Override
    public List<EquipoEntidad> buscarEquipos(String texto) {
        String buscado = sinAcentos(texto);
        List<EquipoEntidad> encontrados = new ArrayList<>();
        for (EquipoEntidad equipo : catalogoEquipos) {
            if (sinAcentos(equipo.getMarca() + " " + equipo.getModelo()).contains(buscado)) {
                encontrados.add(equipo);
            }
        }
        return encontrados;
    }

    @Override
    public EquipoEntidad buscarEquipoPorId(Long idEquipo) {
        for (EquipoEntidad equipo : catalogoEquipos) {
            if (Objects.equals(equipo.getIdEquipo(), idEquipo)) {
                return equipo;
            }
        }
        return null;
    }

    @Override
    public List<UnidadFisicaEntidad> obtenerUnidadesDeEquipo(Long idEquipo) {
        List<UnidadFisicaEntidad> delEquipo = new ArrayList<>();
        for (UnidadFisicaEntidad unidad : unidades) {
            if (Objects.equals(equipoDeUnidad.get(unidad.getIdUnidad()), idEquipo)) {
                delEquipo.add(unidad);
            }
        }
        return delEquipo;
    }

    @Override
    public UnidadFisicaEntidad buscarUnidadPorId(Long idUnidad) {
        for (UnidadFisicaEntidad unidad : unidades) {
            if (Objects.equals(unidad.getIdUnidad(), idUnidad)) {
                return unidad;
            }
        }
        return null;
    }

    @Override
    public void actualizarUnidad(UnidadFisicaEntidad unidad) {
        for (int i = 0; i < unidades.size(); i++) {
            if (Objects.equals(unidades.get(i).getIdUnidad(), unidad.getIdUnidad())) {
                unidades.set(i, unidad);
                return;
            }
        }
    }

    // ---------------------------------------------------------------- mantenimiento (CU-02)
    @Override
    public List<UnidadFisicaEntidad> consultarUnidades() {
        return new ArrayList<>(unidades);
    }

    @Override
    public List<OcupacionUnidadEntidad> consultarOcupaciones(Long idUnidad) {
        UnidadFisicaEntidad unidad = buscarUnidadPorId(idUnidad);
        if (unidad == null || unidad.getOcupaciones() == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(unidad.getOcupaciones());
    }

    @Override
    public EquipoEntidad buscarEquipoDeUnidad(Long idUnidad) {
        return buscarEquipoPorId(equipoDeUnidad.get(idUnidad));
    }

    @Override
    public RegistroDanioEntidad consultarReporte(Long idUnidad) {
        RegistroDanioEntidad ultimo = null;
        for (RegistroDanioEntidad reporte : reportes.values()) {
            if (Objects.equals(reporte.getIdUnidad(), idUnidad)) {
                ultimo = reporte;
            }
        }
        return ultimo;
    }

    @Override
    public RegistroDanioEntidad actualizarReporte(RegistroDanioEntidad reporte) {
        RegistroDanioEntidad guardado = reportes.get(reporte.getIdRegistroDanio());
        if (guardado == null) {
            throw new IllegalArgumentException("No existe el reporte " + reporte.getIdRegistroDanio() + ".");
        }
        if (reporte.getIdUnidad() != null) {
            guardado.setIdUnidad(reporte.getIdUnidad());
        }
        guardado.setEstado(reporte.getEstado());
        return guardado;
    }

    @Override
    public List<DetalleDanioEntidad> consultarDanos(Long idRegistroDanio) {
        List<DetalleDanioEntidad> delReporte = new ArrayList<>();
        for (DetalleDanioEntidad dano : danos.values()) {
            if (Objects.equals(dano.getIdRegistroDanio(), idRegistroDanio)) {
                delReporte.add(dano);
            }
        }
        return delReporte;
    }

    @Override
    public DetalleDanioEntidad buscarDano(Long idDano) {
        return danos.get(idDano);
    }

    @Override
    public DetalleDanioEntidad actualizarDano(DetalleDanioEntidad dano) {
        if (!danos.containsKey(dano.getIdDano())) {
            throw new IllegalArgumentException("No existe el daño " + dano.getIdDano() + ".");
        }
        danos.put(dano.getIdDano(), dano);
        return dano;
    }

    @Override
    public MantenimientoEntidad guardarMantenimiento(MantenimientoEntidad mantenimiento) {
        Long id = (long) mantenimientos.size() + 1;
        mantenimiento.setIdMantenimiento(id);
        mantenimientos.put(id, mantenimiento);
        return mantenimiento;
    }

    @Override
    public TrabajoMantenimientoEntidad guardarTrabajo(TrabajoMantenimientoEntidad trabajo) {
        Long id = (long) trabajos.size() + 1;
        trabajo.setIdTrabajo(id);
        trabajos.put(id, trabajo);
        return trabajo;
    }

    // ---------------------------------------------------------------- solicitudes y cancelaciones
    @Override
    public SolicitudRentaEntidad registrarSolicitud(SolicitudRentaEntidad solicitud) {
        SolicitudRentaEntidad anterior = solicitudes.get(solicitud.getFolio());
        solicitud.setIdSolicitud(anterior != null ? anterior.getIdSolicitud() : siguienteSolicitud++);
        solicitudes.put(solicitud.getFolio(), solicitud);
        return solicitud;
    }

    @Override
    public SolicitudRentaEntidad buscarSolicitudPorFolio(String folio) {
        return folio == null ? null : solicitudes.get(folio);
    }

    @Override
    public boolean eliminarSolicitud(String folio) {
        return folio != null && solicitudes.remove(folio) != null;
    }

    @Override
    public CancelacionEntidad registrarCancelacion(CancelacionEntidad cancelacion) {
        cancelaciones.add(cancelacion);
        return cancelacion;
    }

    // ---------------------------------------------------------------- evaluación, cotización y decisión
    @Override
    public EvaluacionTecnicaEntidad registrarEvaluacion(String folio, EvaluacionTecnicaEntidad evaluacion) {
        evaluaciones.put(folio, evaluacion);
        return evaluacion;
    }

    @Override
    public boolean eliminarEvaluacion(String folio) {
        return folio != null && evaluaciones.remove(folio) != null;
    }

    @Override
    public CotizacionEntidad registrarCotizacion(CotizacionEntidad cotizacion) {
        CotizacionEntidad anterior = cotizaciones.get(cotizacion.getFolioSolicitud());
        cotizacion.setIdCotizacion(anterior != null ? anterior.getIdCotizacion() : siguienteCotizacion++);
        cotizaciones.put(cotizacion.getFolioSolicitud(), cotizacion);
        return cotizacion;
    }

    @Override
    public boolean eliminarCotizacion(String folio) {
        return folio != null && cotizaciones.remove(folio) != null;
    }

    @Override
    public DecisionClienteEntidad registrarDecision(String folio, DecisionClienteEntidad decision) {
        decisiones.put(folio, decision);
        return decision;
    }

    // ---------------------------------------------------------------- contratación y orden
    @Override
    public ContratacionRentaEntidad registrarContratacion(ContratacionRentaEntidad contratacion) {
        contratacion.setIdContratacion(siguienteContratacion++);
        contrataciones.put(contratacion.getIdContratacion(), contratacion);
        return contratacion;
    }

    @Override
    public boolean eliminarContratacion(Long idContratacion) {
        return idContratacion != null && contrataciones.remove(idContratacion) != null;
    }

    @Override
    public OrdenEntregaEntidad registrarOrden(Long idContratacion, OrdenEntregaEntidad orden) {
        ContratacionRentaEntidad contratacion = contrataciones.get(idContratacion);
        if (contratacion == null) {
            return null;
        }
        orden.setIdOrdenEntrega(siguienteOrden++);
        orden.setFolioSolicitud(contratacion.getFolioSolicitud());
        contratacion.setOrdenEntrega(orden);
        return orden;
    }

    @Override
    public OrdenEntregaEntidad registrarOrdenRechazo(String folio, OrdenEntregaEntidad orden) {
        orden.setIdOrdenEntrega(siguienteOrden++);
        orden.setFolioSolicitud(folio);
        rechazos.put(folio, orden);
        return orden;
    }

    private String sinAcentos(String texto) {
        if (texto == null) {
            return "";
        }
        return Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase().trim();
    }
}
