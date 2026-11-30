package almacentemporal;

import Entidades.AccesorioEntidad;
import Entidades.ClienteEntidad;
import Entidades.ClienteEmpresaEntidad;
import Entidades.EquipoEntidad;
import Entidades.EquipoSolicitadoEntidad;
import Entidades.EvaluacionTecnica;
import Entidades.OcupacionUnidad;
import Entidades.PeriodoSolicitado;
import Entidades.RequerimientoTecnico;
import Entidades.RequisitoRenta;
import Entidades.SolicitudRentaEntidad;
import Entidades.UnidadFisica;
import java.text.Normalizer;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.UnaryOperator;
import objetosdto.AccesorioDTO;
import objetosdto.ClienteDTO;
import objetosdto.ClienteEmpresaDTO;
import objetosdto.ContratacionRentaDTO;
import objetosdto.CotizacionDTO;
import objetosdto.DecisionClienteDTO;
import objetosdto.DetalleCotizacionDTO;
import objetosdto.EquipoDTO;
import objetosdto.OcupacionUnidadDTO;
import objetosdto.OrdenEntregaDTO;
import objetosdto.RequisitoRentaDTO;
import objetosdto.UnidadFisicaDTO;

/**
 * Los datos se cargan una vez con la información de prueba del escenario y se quedan mientras
 * la aplicación está abierta. Se guardan y se regresan copias: quien quiera cambiar algo lo tiene
 * que registrar o actualizar aquí. Solo guarda y busca; no decide nada del negocio.
 *
 * @author BALAMRUSH
 */
public class AlmacenTemporal implements IAlmacenTemporal {

    private static AlmacenTemporal instance;

    private final List<ClienteEntidad> clientes = new ArrayList<>();
    private final List<EquipoEntidad> catalogoEquipos = new ArrayList<>();
    private final List<UnidadFisicaDTO> unidades = new ArrayList<>();
    private final List<Long> equipoDeUnidad = new ArrayList<>();
    private final List<RequisitoRentaDTO> requisitos = new ArrayList<>();
    private final List<SolicitudRentaEntidad> solicitudes = new ArrayList<>();
    private final List<CotizacionDTO> cotizaciones = new ArrayList<>();
    private final List<ContratacionRentaDTO> contrataciones = new ArrayList<>();
    private final List<OrdenEntregaDTO> ordenes = new ArrayList<>();
    private int siguienteNumeroFolio = 89241;

    private AlmacenTemporal() {
        cargarClientes();
        cargarCatalogo();
        cargarUnidades();
        requisitos.add(new RequisitoRentaDTO("Identificación oficial", true, "Cumplida", null));
        requisitos.add(new RequisitoRentaDTO("Depósito de garantía", true, "Cubierto", 3200.0));
    }

    // Hay un solo almacén mientras la aplicación está abierta: lo comparten todos los objetos de negocio
    public static AlmacenTemporal getInstance() {
        if (instance == null) {
            instance = new AlmacenTemporal();
        }
        return instance;
    }

    // ---------------------------------------------------------------- datos de prueba
    private void cargarClientes() {
        clientes.add(new ClienteEntidad(1L, "Julián Martínez García", "MARJ8503158A1", "6449876543", "julianmar12@gmail.com", "Particular"));
        ClienteEmpresaEntidad empresa = new ClienteEmpresaEntidad();
        empresa.setIdCliente(4L);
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
        catalogoEquipos.add(new EquipoEntidad(1L, "JCB", "Retroexcavadora JCB",
                109.0, null, null, null, null, new ArrayList<>()));
        catalogoEquipos.add(new EquipoEntidad(2L, "CAT", "Excavadora CAT 320",
                null, null, null, null, 1500.0, accesoriosExcavadora()));
        catalogoEquipos.add(new EquipoEntidad(3L, "CAT", "Excavadora CAT 336",
                null, null, null, null, 1500.0, accesoriosExcavadora()));
    }

    // Tres unidades por equipo, como en el escenario: la 1 libre, la 2 en mantenimiento y la 3 rentada del 13 al 15
    private void cargarUnidades() {
        String[][] numeros = {{"J-001", "J-002", "J-003"}, {"M-001", "M-002", "M-003"}, {"N-001", "N-002", "N-003"}};
        long id = 1;
        for (int e = 0; e < numeros.length; e++) {
            Long idEquipo = (long) (e + 1);
            agregarUnidad(id++, idEquipo, numeros[e][0], "Disponible", new ArrayList<>());
            List<OcupacionUnidadDTO> mantenimiento = new ArrayList<>();
            mantenimiento.add(new OcupacionUnidadDTO(LocalDate.of(2026, 9, 10), LocalDate.of(2026, 9, 15), "Mantenimiento preventivo", "En curso"));
            agregarUnidad(id++, idEquipo, numeros[e][1], "En mantenimiento", mantenimiento);
            List<OcupacionUnidadDTO> renta = new ArrayList<>();
            renta.add(new OcupacionUnidadDTO(LocalDate.of(2026, 9, 13), LocalDate.of(2026, 9, 15), "Renta", "Confirmada"));
            agregarUnidad(id++, idEquipo, numeros[e][2], "Ocupada", renta);
        }
    }

    private void agregarUnidad(Long id, Long idEquipo, String numero, String estado, List<OcupacionUnidadDTO> ocupaciones) {
        unidades.add(new UnidadFisicaDTO(id, numero, estado, null, null, ocupaciones));
        equipoDeUnidad.add(idEquipo);
    }

    private List<AccesorioEntidad> accesoriosExcavadora() {
        List<AccesorioEntidad> accesorios = new ArrayList<>();
        accesorios.add(new AccesorioEntidad(1L, "Kit de señalización", null, 300.0, true));
        accesorios.add(new AccesorioEntidad(2L, "Cucharón adicional 1.20 m", null, 200.0, false));
        return accesorios;
    }

    // ---------------------------------------------------------------- clientes
    @Override
    public List<ClienteEntidad> obtenerClientes() {
        List<ClienteEntidad> lista = new ArrayList<>();
        for (ClienteEntidad c : clientes) {
            lista.add(copia(c));
        }
        return lista;
    }

    // Los filtros de identificación también permiten buscar por tipo de cliente.
    @Override
    public List<ClienteEntidad> buscarClientes(String filtro, String texto) {
        String buscado = sinAcentos(texto);
        List<ClienteEntidad> encontrados = new ArrayList<>();
        for (ClienteEntidad c : clientes) {
            String dato = switch (filtro == null ? "" : filtro) {
                case "Nombre" -> c.getNombre();
                case "Teléfono" -> c.getTelefono();
                case "Tipo" -> c.getTipoCliente();
                default -> c.getRfc();
            };
            if (sinAcentos(dato).contains(buscado)) {
                encontrados.add(copia(c));
            }
        }
        return encontrados;
    }

    @Override
    public ClienteEntidad buscarClientePorRfc(String rfc) {
        for (ClienteEntidad c : clientes) {
            if (c.getRfc() != null && c.getRfc().equalsIgnoreCase(rfc == null ? "" : rfc.trim())) {
                return copia(c);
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
        ClienteEntidad nuevo = copia(cliente);
        nuevo.setIdCliente(mayor + 1);
        clientes.add(nuevo);
        return copia(nuevo);
    }

    @Override
    public void actualizarCliente(ClienteEntidad cliente) {
        for (int i = 0; i < clientes.size(); i++) {
            if (Objects.equals(clientes.get(i).getIdCliente(), cliente.getIdCliente())) {
                clientes.set(i, copia(cliente));
                return;
            }
        }
    }

    // ---------------------------------------------------------------- equipos y unidades
    @Override
    public List<EquipoEntidad> obtenerCatalogoEquipo() {
        List<EquipoEntidad> lista = new ArrayList<>();
        for (EquipoEntidad e : catalogoEquipos) {
            lista.add(copia(e));
        }
        return lista;
    }

    @Override
    public List<EquipoEntidad> buscarEquipos(String texto) {
        String buscado = sinAcentos(texto);
        List<EquipoEntidad> encontrados = new ArrayList<>();
        for (EquipoEntidad e : catalogoEquipos) {
            if (sinAcentos(e.getMarca() + " " + e.getModelo()).contains(buscado)) {
                encontrados.add(copia(e));
            }
        }
        return encontrados;
    }

    @Override
    public EquipoEntidad buscarEquipoPorId(Long idEquipo) {
        for (EquipoEntidad e : catalogoEquipos) {
            if (Objects.equals(e.getIdEquipo(), idEquipo)) {
                return copia(e);
            }
        }
        return null;
    }

    @Override
    public List<UnidadFisicaDTO> obtenerUnidadesDeEquipo(Long idEquipo) {
        List<UnidadFisicaDTO> lista = new ArrayList<>();
        for (int i = 0; i < unidades.size(); i++) {
            if (Objects.equals(equipoDeUnidad.get(i), idEquipo)) {
                lista.add(copia(unidades.get(i)));
            }
        }
        return lista;
    }

    @Override
    public UnidadFisicaDTO buscarUnidadPorId(Long idUnidad) {
        for (UnidadFisicaDTO u : unidades) {
            if (Objects.equals(u.getIdUnidad(), idUnidad)) {
                return copia(u);
            }
        }
        return null;
    }

    @Override
    public void actualizarUnidad(UnidadFisicaDTO unidad) {
        for (int i = 0; i < unidades.size(); i++) {
            if (Objects.equals(unidades.get(i).getIdUnidad(), unidad.getIdUnidad())) {
                unidades.set(i, copia(unidad));
                return;
            }
        }
    }

    // ---------------------------------------------------------------- solicitudes
    @Override
    public String siguienteFolio() {
        return "FOL-" + siguienteNumeroFolio;
    }

    @Override
    public SolicitudRentaEntidad registrarSolicitud(SolicitudRentaEntidad solicitud) {
        SolicitudRentaEntidad nueva = copia(solicitud);
        if (nueva.getFolio() == null || buscarSolicitudPorFolio(nueva.getFolio()) != null) {
            nueva.setFolio(siguienteFolio());
        }
        if (nueva.getFolio().equals(siguienteFolio())) {
            siguienteNumeroFolio++;
        }
        nueva.setIdSolicitud((long) solicitudes.size() + 1);
        solicitudes.add(nueva);
        return copia(nueva);
    }

    @Override
    public void actualizarSolicitud(SolicitudRentaEntidad solicitud) {
        for (int i = 0; i < solicitudes.size(); i++) {
            if (Objects.equals(solicitudes.get(i).getFolio(), solicitud.getFolio())) {
                solicitudes.set(i, copia(solicitud));
                return;
            }
        }
    }

    @Override
    public SolicitudRentaEntidad buscarSolicitudPorFolio(String folio) {
        for (SolicitudRentaEntidad s : solicitudes) {
            if (Objects.equals(s.getFolio(), folio)) {
                return copia(s);
            }
        }
        return null;
    }

    @Override
    public List<SolicitudRentaEntidad> obtenerSolicitudes() {
        List<SolicitudRentaEntidad> lista = new ArrayList<>();
        for (SolicitudRentaEntidad s : solicitudes) {
            lista.add(copia(s));
        }
        return lista;
    }

    // ---------------------------------------------------------------- cotizaciones y contrataciones
    @Override
    public CotizacionDTO registrarCotizacion(CotizacionDTO cotizacion) {
        CotizacionDTO nueva = copia(cotizacion);
        nueva.setIdCotizacion((long) cotizaciones.size() + 1);
        cotizaciones.add(nueva);
        return copia(nueva);
    }

    @Override
    public void actualizarCotizacion(CotizacionDTO cotizacion) {
        for (int i = 0; i < cotizaciones.size(); i++) {
            if (Objects.equals(cotizaciones.get(i).getIdCotizacion(), cotizacion.getIdCotizacion())) {
                cotizaciones.set(i, copia(cotizacion));
                return;
            }
        }
    }

    // La cotización de una solicitud (si se rehízo, la última)
    @Override
    public CotizacionDTO buscarCotizacionPorFolio(String folio) {
        CotizacionDTO encontrada = null;
        for (CotizacionDTO c : cotizaciones) {
            if (Objects.equals(c.getFolioSolicitud(), folio)) {
                encontrada = c;
            }
        }
        return encontrada == null ? null : copia(encontrada);
    }

    @Override
    public ContratacionRentaDTO registrarContratacion(ContratacionRentaDTO contratacion) {
        ContratacionRentaDTO nueva = copia(contratacion);
        String folio = nueva.getFolioSolicitud();
        if (folio != null) {
            for (int i = 0; i < contrataciones.size(); i++) {
                ContratacionRentaDTO anterior = contrataciones.get(i);
                if (folio.equals(anterior.getFolioSolicitud())) {
                    nueva.setIdContratacion(anterior.getIdContratacion());
                    contrataciones.set(i, nueva);
                    return copia(nueva);
                }
            }
        }
        nueva.setIdContratacion((long) contrataciones.size() + 1);
        contrataciones.add(nueva);
        return copia(nueva);
    }

    @Override
    public ContratacionRentaDTO buscarContratacionPorFolio(String folio) {
        ContratacionRentaDTO encontrada = null;
        for (ContratacionRentaDTO c : contrataciones) {
            if (Objects.equals(c.getFolioSolicitud(), folio)) {
                encontrada = c;
            }
        }
        return encontrada == null ? null : copia(encontrada);
    }

    @Override
    public List<ContratacionRentaDTO> obtenerContrataciones() {
        List<ContratacionRentaDTO> lista = new ArrayList<>();
        for (ContratacionRentaDTO c : contrataciones) {
            lista.add(copia(c));
        }
        return lista;
    }

    @Override
    public OrdenEntregaDTO registrarOrdenEntrega(OrdenEntregaDTO orden) {
        OrdenEntregaDTO nueva = copia(orden);
        nueva.setIdOrdenEntrega((long) ordenes.size() + 1);
        ordenes.add(nueva);
        return copia(nueva);
    }

    // ---------------------------------------------------------------- requisitos
    @Override
    public List<RequisitoRentaDTO> obtenerRequisitosRenta() {
        List<RequisitoRentaDTO> lista = new ArrayList<>();
        for (RequisitoRentaDTO r : requisitos) {
            lista.add(new RequisitoRentaDTO(r.getDescripcion(), r.getEsObligatorio(), r.getEstadoRequisito(), r.getMonto()));
        }
        return lista;
    }

    // ---------------------------------------------------------------- copias
    private ClienteEntidad copia(ClienteEntidad c) {
        ClienteEntidad nuevo;
        if (c instanceof ClienteEmpresaEntidad e) {
            ClienteEmpresaEntidad empresa = new ClienteEmpresaEntidad();
            empresa.setNombreEncargadoEmpresa(e.getNombreEncargadoEmpresa());
            empresa.setPuestoEncargadoEmpresa(e.getPuestoEncargadoEmpresa());
            empresa.setTelefonoEncargadoEmpresa(e.getTelefonoEncargadoEmpresa());
            empresa.setArchivoIdentificacionEncargado(e.getArchivoIdentificacionEncargado());
            nuevo = empresa;
        } else {
            nuevo = new ClienteEntidad();
        }
        nuevo.setIdCliente(c.getIdCliente());
        nuevo.setNombre(c.getNombre());
        nuevo.setRfc(c.getRfc());
        nuevo.setTelefono(c.getTelefono());
        nuevo.setCorreo(c.getCorreo());
        nuevo.setTipoCliente(c.getTipoCliente());
        return nuevo;
    }

    private EquipoEntidad copia(EquipoEntidad equipo) {
        if (equipo == null) {
            return null;
        }
        List<AccesorioEntidad> accesorios = copiarLista(equipo.getAccesorios(), accesorio -> new AccesorioEntidad(
                accesorio.getIdAccesorio(), accesorio.getNombre(), accesorio.getTipo(), accesorio.getCostoRenta(), accesorio.getEsObligatorio()));
        return new EquipoEntidad(equipo.getIdEquipo(), equipo.getMarca(), equipo.getModelo(), equipo.getPotencia(), equipo.getPeso(),
                equipo.getAnchoOperacion(), equipo.getProfundidadExcavacion(), equipo.getCostoDiario(), accesorios);
    }

    private EquipoSolicitadoEntidad copia(EquipoSolicitadoEntidad equipo) {
        return new EquipoSolicitadoEntidad(equipo.getDescripcionEquipo(), equipo.getCantidad(), copia(equipo.getEvaluacion()));
    }

    private EvaluacionTecnica copia(EvaluacionTecnica evaluacion) {
        return evaluacion == null ? null : new EvaluacionTecnica(evaluacion.getResultado(), evaluacion.getMotivoIncumplimiento(),
                evaluacion.getFechaEvaluacion(), copia(evaluacion.getRecomendado()), copia(evaluacion.getAlternativo()));
    }

    private UnidadFisica copia(UnidadFisica unidadSeleccionada) {
        if (unidadSeleccionada == null) {
            return null;
        }
        List<OcupacionUnidad> ocupaciones = copiarLista(unidadSeleccionada.getOcupaciones(), ocupacion -> new OcupacionUnidad(
                ocupacion.getFechaInicio(), ocupacion.getFechaFin(), ocupacion.getMotivoOcupacion(), ocupacion.getEstadoOcupacion()));
        return new UnidadFisica(unidadSeleccionada.getIdUnidad(), unidadSeleccionada.getNumeroEconomico(), unidadSeleccionada.getEstadoUnidad(),
                unidadSeleccionada.getUbicacion(), unidadSeleccionada.getHorasUso(), ocupaciones);
    }

    private <T> List<T> copiarLista(List<T> originales, UnaryOperator<T> copiar) {
        List<T> copias = new ArrayList<>();
        if (originales != null) {
            for (T original : originales) {
                copias.add(original == null ? null : copiar.apply(original));
            }
        }
        return copias;
    }

    private SolicitudRentaEntidad copia(SolicitudRentaEntidad s) {
        SolicitudRentaEntidad nueva = new SolicitudRentaEntidad();
        nueva.setIdSolicitud(s.getIdSolicitud());
        nueva.setFolio(s.getFolio());
        nueva.setFechaSolicitud(s.getFechaSolicitud());
        nueva.setNombreObra(s.getNombreObra());
        nueva.setDireccionObra(s.getDireccionObra());
        nueva.setDescripcionActividad(s.getDescripcionActividad());
        nueva.setCondicionesEspeciales(s.getCondicionesEspeciales());
        nueva.setEstadoSolicitud(s.getEstadoSolicitud());
        nueva.setMotivoCancelacion(s.getMotivoCancelacion());
        nueva.setCliente(s.getCliente() == null ? null : copia(s.getCliente()));
        PeriodoSolicitado p = s.getPeriodo();
        nueva.setPeriodo(p == null ? null : new PeriodoSolicitado(p.getFechaInicio(), p.getFechaFin(), p.getDiasRenta()));
        nueva.setEquiposSolicitados(copiarLista(s.getEquiposSolicitados(), this::copia));
        nueva.setRequerimientos(copiarLista(s.getRequerimientos(), r -> new RequerimientoTecnico(
                r.getCaracteristica(), r.getValorRequerido(), r.getUnidadMedida(), r.getTipoLimite())));
        nueva.setRequisitos(copiarLista(s.getRequisitos(), r -> new RequisitoRenta(
                r.getDescripcion(), r.getEsObligatorio(), r.getEstadoRequisito(), r.getMonto())));
        nueva.setUnidadSeleccionada(copia(s.getUnidadSeleccionada()));
        return nueva;
    }

    private ClienteDTO copia(ClienteDTO c) {
        ClienteDTO nuevo;
        if (c instanceof ClienteEmpresaDTO e) {
            ClienteEmpresaDTO empresa = new ClienteEmpresaDTO();
            empresa.setNombreEncargadoEmpresa(e.getNombreEncargadoEmpresa());
            empresa.setPuestoEncargadoEmpresa(e.getPuestoEncargadoEmpresa());
            empresa.setTelefonoEncargadoEmpresa(e.getTelefonoEncargadoEmpresa());
            empresa.setArchivoIdentificacionEncargado(e.getArchivoIdentificacionEncargado());
            nuevo = empresa;
        } else {
            nuevo = new ClienteDTO();
        }
        nuevo.setIdCliente(c.getIdCliente());
        nuevo.setNombre(c.getNombre());
        nuevo.setRfc(c.getRfc());
        nuevo.setTelefono(c.getTelefono());
        nuevo.setCorreo(c.getCorreo());
        nuevo.setTipoCliente(c.getTipoCliente());
        return nuevo;
    }

    private EquipoDTO copia(EquipoDTO e) {
        return new EquipoDTO(e.getIdEquipo(), e.getMarca(), e.getModelo(), e.getPotencia(), e.getPeso(),
                e.getAnchoOperacion(), e.getProfundidadExcavacion(), e.getCostoDiario(), copiaAccesorios(e.getAccesorios()));
    }

    private UnidadFisicaDTO copia(UnidadFisicaDTO u) {
        List<OcupacionUnidadDTO> ocupaciones = new ArrayList<>();
        for (OcupacionUnidadDTO o : u.getOcupaciones() == null ? new ArrayList<OcupacionUnidadDTO>() : u.getOcupaciones()) {
            ocupaciones.add(new OcupacionUnidadDTO(o.getFechaInicio(), o.getFechaFin(), o.getMotivoOcupacion(), o.getEstadoOcupacion()));
        }
        return new UnidadFisicaDTO(u.getIdUnidad(), u.getNumeroEconomico(), u.getEstadoUnidad(), u.getUbicacion(), u.getHorasUso(), ocupaciones);
    }

    private AccesorioDTO copia(AccesorioDTO a) {
        return a == null ? null : new AccesorioDTO(a.getIdAccesorio(), a.getNombre(), a.getTipo(), a.getCostoRenta(), a.getEsObligatorio());
    }

    private List<AccesorioDTO> copiaAccesorios(List<AccesorioDTO> accesorios) {
        List<AccesorioDTO> lista = new ArrayList<>();
        if (accesorios != null) {
            for (AccesorioDTO a : accesorios) {
                lista.add(copia(a));
            }
        }
        return lista;
    }

    private CotizacionDTO copia(CotizacionDTO c) {
        List<DetalleCotizacionDTO> detalles = new ArrayList<>();
        if (c.getDetalles() != null) {
            for (DetalleCotizacionDTO d : c.getDetalles()) {
                detalles.add(new DetalleCotizacionDTO(d.getTipoConcepto(), d.getDescripcion(), d.getCantidad(), d.getPrecioUnitario(),
                        d.getImporte(), d.getEquipo() == null ? null : copia(d.getEquipo()), copia(d.getAccesorio())));
            }
        }
        DecisionClienteDTO d = c.getDecision();
        CotizacionDTO nueva = new CotizacionDTO(c.getIdCotizacion(), c.getFechaEmision(), c.getVigencia(), c.getSubtotal(), c.getIva(),
                c.getTotal(), detalles, d == null ? null : new DecisionClienteDTO(d.getFechaDecision(), d.getTipoDecision(), d.getObservaciones()));
        nueva.setDepositoGarantia(c.getDepositoGarantia());
        nueva.setFolioSolicitud(c.getFolioSolicitud());
        return nueva;
    }

    private ContratacionRentaDTO copia(ContratacionRentaDTO c) {
        ContratacionRentaDTO nueva = new ContratacionRentaDTO();
        nueva.setIdContratacion(c.getIdContratacion());
        nueva.setFolioSolicitud(c.getFolioSolicitud());
        nueva.setFechaFormalizacion(c.getFechaFormalizacion());
        nueva.setFechaInicio(c.getFechaInicio());
        nueva.setFechaFin(c.getFechaFin());
        nueva.setTarifaAcordada(c.getTarifaAcordada());
        nueva.setDepositoGarantia(c.getDepositoGarantia());
        nueva.setEstado(c.getEstado());
        nueva.setCondicionesAcordadas(c.getCondicionesAcordadas());
        nueva.setCliente(c.getCliente() == null ? null : copia(c.getCliente()));
        nueva.setUnidad(c.getUnidad() == null ? null : copia(c.getUnidad()));
        nueva.setAccesorios(copiaAccesorios(c.getAccesorios()));
        nueva.setOrdenEntrega(c.getOrdenEntrega() == null ? null : copia(c.getOrdenEntrega()));
        return nueva;
    }

    private OrdenEntregaDTO copia(OrdenEntregaDTO o) {
        return new OrdenEntregaDTO(o.getIdOrdenEntrega(), o.getFechaGeneracion(), o.getFechaEntrega(),
                o.getDireccionEntrega(), o.getHorario(), o.getEstadoOrden(), o.getFolioSolicitud());
    }

    private String sinAcentos(String texto) {
        if (texto == null) {
            return "";
        }
        return Normalizer.normalize(texto.trim(), Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase();
    }
}
