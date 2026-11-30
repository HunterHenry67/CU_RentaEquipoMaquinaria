/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package almacentemporal;

import Entidades.AccesorioEntidad;
import Entidades.ClienteEmpresaEntidad;
import Entidades.ClienteEntidad;
import Entidades.EquipoEntidad;
import Entidades.SolicitudRentaEntidad;
import java.text.Normalizer;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import objetosdto.AccesorioDTO;
import objetosdto.ClienteDTO;
import objetosdto.ClienteEmpresaDTO;
import objetosdto.ContratacionRentaDTO;
import objetosdto.CotizacionDTO;
import objetosdto.DecisionClienteDTO;
import objetosdto.DetalleCotizacionDTO;
import objetosdto.EquipoDTO;
import objetosdto.EquipoSolicitadoDTO;
import objetosdto.EvaluacionTecnicaDTO;
import objetosdto.OcupacionUnidadDTO;
import objetosdto.OrdenEntregaDTO;
import objetosdto.PeriodoSolicitadoDTO;
import objetosdto.RequerimientoTecnicoDTO;
import objetosdto.RequisitoRentaDTO;
import objetosdto.SolicitudRentaDTO;
import objetosdto.UnidadFisicaDTO;

/**
 * Los datos se cargan una vez con la información de prueba del escenario y se
 * quedan mientras la aplicación está abierta. Se guardan y se regresan copias:
 * quien quiera cambiar algo lo tiene que registrar o actualizar aquí. Solo
 * guarda y busca; no decide nada del negocio.
 *
 * @author BALAMRUSH
 */
public class AlmacenTemporal implements IAlmacenTemporal {

    private static final double POTENCIA_CASO_BASE = 120.0;
    private static final double PESO_CASO_BASE = 22.0;
    private static final double ANCHO_CASO_BASE = 4.20;
    private static final double PROFUNDIDAD_CASO_BASE = 3.50;
    private static final double TARIFA_EXCAVADORA = 1500.0;

    private final List<ClienteEntidad> clientes = new ArrayList<>();
    private final List<EquipoEntidad> catalogoEquipos = new ArrayList<>();
    private final List<UnidadFisicaDTO> unidades = new ArrayList<>();
    private final List<Long> equipoDeUnidad = new ArrayList<>();
    private final List<RequisitoRentaDTO> requisitos = new ArrayList<>();
    private final List<SolicitudRentaEntidad> solicitudes = new ArrayList<>();
    private final List<CotizacionDTO> cotizaciones = new ArrayList<>();
    private final List<ContratacionRentaDTO> contrataciones = new ArrayList<>();
    private final List<DecisionClienteDTO> decisiones = new ArrayList<>();
    private final List<OrdenEntregaDTO> ordenesEntrega = new ArrayList<>();
    private int siguienteNumeroFolio = 89241;

    public AlmacenTemporal() {
        cargarClientes();
        cargarCatalogo();
        cargarUnidades();
        requisitos.add(new RequisitoRentaDTO("Identificación oficial", true, "Cumplida", null));
        requisitos.add(new RequisitoRentaDTO("Depósito de garantía", true, "Cubierto", 3200.0));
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
        EquipoEntidad jcb = new EquipoEntidad(1L, "JCB", "Retroexcavadora JCB",109.0, null, null, null, null, new ArrayList<>());
        catalogoEquipos.add(jcb);
        catalogoEquipos.add(excavadoraCasoBase(2L, "Excavadora CAT 320"));
        catalogoEquipos.add(excavadoraCasoBase(3L, "Excavadora CAT 336"));
    }

    private EquipoEntidad excavadoraCasoBase(Long id, String modelo) {
        // El catálogo académico usa el perfil técnico definido para el caso base.
        return new EquipoEntidad(id, "CAT", modelo, POTENCIA_CASO_BASE, PESO_CASO_BASE,
                ANCHO_CASO_BASE, PROFUNDIDAD_CASO_BASE, TARIFA_EXCAVADORA, accesoriosExcavadora());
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
        return new ArrayList<>(clientes);
    }

    // filtro: "Nombre", "Teléfono" o "RFC" (como el combo de Identificación de cliente)
    @Override
    public List<ClienteEntidad> buscarClientes(String filtro, String texto) {
        String buscado = sinAcentos(texto);
        List<ClienteEntidad> encontrados = new ArrayList<>();
        for (ClienteEntidad c : clientes) {
            String dato = "Nombre".equals(filtro) ? c.getNombre() : "Teléfono".equals(filtro) ? c.getTelefono() : c.getRfc();
            if (sinAcentos(dato).contains(buscado)) {
                encontrados.add(c);
            }
        }
        return encontrados;
    }

    @Override
    public ClienteEntidad buscarClientePorId(Long idCliente) {
        for (ClienteEntidad c : clientes) {
            if (Objects.equals(c.getIdCliente(), idCliente)) {
                return c;
            }
        }
        return null;
    }

    @Override
    public ClienteEntidad buscarClientePorRfc(String rfc) {
        for (ClienteEntidad c : clientes) {
            if (c.getRfc() != null && c.getRfc().equalsIgnoreCase(rfc == null ? "" : rfc.trim())) {
                return c;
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
        ClienteEntidad nuevo = cliente;
        nuevo.setIdCliente(mayor + 1);
        clientes.add(nuevo);
        return nuevo;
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
        for (EquipoEntidad e : catalogoEquipos) {
            if (sinAcentos(e.getMarca() + " " + e.getModelo()).contains(buscado)) {
                encontrados.add(e);
            }
        }
        return encontrados;
    }

    @Override
    public EquipoEntidad buscarEquipoPorId(Long idEquipo) {
        for (EquipoEntidad e : catalogoEquipos) {
            if (e.getIdEquipo().equals(idEquipo)) {
                return e;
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
        solicitud.setIdSolicitud((long) solicitudes.size() + 1);
        solicitudes.add(solicitud);
        return solicitud;
    }

    @Override
    public void actualizarSolicitud(SolicitudRentaEntidad solicitud) {
        for (int i = 0; i < solicitudes.size(); i++) {
            if (Objects.equals(solicitudes.get(i).getFolio(), solicitud.getFolio())) {
                solicitudes.set(i, solicitud);
                return;
            }
        }
    }

    @Override
    public SolicitudRentaEntidad buscarSolicitudPorFolio(String folio) {
        for (SolicitudRentaEntidad s : solicitudes) {
            if (Objects.equals(s.getFolio(), folio)) {
                return s;
            }
        }
        return null;
    }

    @Override
    public List<SolicitudRentaEntidad> obtenerSolicitudes() {
        List<SolicitudRentaEntidad> lista = new ArrayList<>();
        for (SolicitudRentaEntidad s : solicitudes) {
            lista.add(s);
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
    public List<CotizacionDTO> obtenerCotizaciones() {
        List<CotizacionDTO> lista = new ArrayList<>();
        for (CotizacionDTO c : cotizaciones) {
            lista.add(copia(c));
        }
        return lista;
    }

    @Override
    public ContratacionRentaDTO registrarContratacion(ContratacionRentaDTO contratacion) {
        ContratacionRentaDTO nueva = copia(contratacion);
        nueva.setIdContratacion((long) contrataciones.size() + 1);
        if (nueva.getOrdenEntrega() != null) {
            nueva.getOrdenEntrega().setIdOrdenEntrega(nueva.getIdContratacion());
        }
        contrataciones.add(nueva);
        return copia(nueva);
    }

    // La contratación de una solicitud (si hubo más de una, la última)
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

    private SolicitudRentaDTO copia(SolicitudRentaDTO s) {
        SolicitudRentaDTO nueva = new SolicitudRentaDTO();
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
        PeriodoSolicitadoDTO p = s.getPeriodo();
        nueva.setPeriodo(p == null ? null : new PeriodoSolicitadoDTO(p.getFechaInicio(), p.getFechaFin(), p.getDiasRenta()));
        List<EquipoSolicitadoDTO> equipos = new ArrayList<>();
        if (s.getEquiposSolicitados() != null) {
            for (EquipoSolicitadoDTO e : s.getEquiposSolicitados()) {
                EvaluacionTecnicaDTO ev = e.getEvaluacion();
                EvaluacionTecnicaDTO evaluacion = ev == null ? null : new EvaluacionTecnicaDTO(ev.getResultado(), ev.getMotivoIncumplimiento(),
                        ev.getFechaEvaluacion(), ev.getRecomendado() == null ? null : copia(ev.getRecomendado()),
                        ev.getAlternativo() == null ? null : copia(ev.getAlternativo()));
                equipos.add(new EquipoSolicitadoDTO(e.getDescripcionEquipo(), e.getCantidad(), evaluacion));
            }
        }
        nueva.setEquiposSolicitados(equipos);
        List<RequerimientoTecnicoDTO> requerimientos = new ArrayList<>();
        if (s.getRequerimientos() != null) {
            for (RequerimientoTecnicoDTO r : s.getRequerimientos()) {
                requerimientos.add(new RequerimientoTecnicoDTO(r.getCaracteristica(), r.getValorRequerido(), r.getUnidadMedida(), r.getTipoLimite()));
            }
        }
        nueva.setRequerimientos(requerimientos);
        List<RequisitoRentaDTO> requisitosSolicitud = new ArrayList<>();
        if (s.getRequisitos() != null) {
            for (RequisitoRentaDTO r : s.getRequisitos()) {
                requisitosSolicitud.add(new RequisitoRentaDTO(r.getDescripcion(), r.getEsObligatorio(), r.getEstadoRequisito(), r.getMonto()));
            }
        }
        nueva.setRequisitos(requisitosSolicitud);
        nueva.setUnidadSeleccionada(s.getUnidadSeleccionada() == null ? null : copia(s.getUnidadSeleccionada()));
        return nueva;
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
        OrdenEntregaDTO o = c.getOrdenEntrega();
        nueva.setOrdenEntrega(o == null ? null : new OrdenEntregaDTO(o.getIdOrdenEntrega(), o.getFechaGeneracion(), o.getFechaEntrega(),
                o.getDireccionEntrega(), o.getHorario(), o.getEstadoOrden(), o.getFolioSolicitud()));
        return nueva;
    }

    private String sinAcentos(String texto) {
        if (texto == null) {
            return "";
        }
        return Normalizer.normalize(texto.trim(), Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase();
    }

    @Override
    public void actualizarContratacion(ContratacionRentaDTO contratacion) {
        if (contratacion == null || contratacion.getIdContratacion() == null) {
            return;
        }
        for (int i = 0; i < contrataciones.size(); i++) {
            if (Objects.equals(contrataciones.get(i).getIdContratacion(), contratacion.getIdContratacion())) {
                contrataciones.set(i, copia(contratacion));
                return;
            }
        }
    }

    @Override
    public void guardarDecision(DecisionClienteDTO decision) {
        if (decision != null) {
            decisiones.add(decision);
        }    
    }

    @Override
    public void guardarContratacion(ContratacionRentaDTO contratacion) {
        if (contratacion != null) {
            contrataciones.add(contratacion);
        }
    }

    @Override
    public void guardarOrdenEntrega(OrdenEntregaDTO orden) {
        if (orden != null) {
            ordenesEntrega.add(orden);
        }
    }
}
