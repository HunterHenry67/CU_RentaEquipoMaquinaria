/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admContratacionRenta;

import objetosNegocio.BO.ContratacionRentaBO;
import objetosNegocio.BO.IContratacionRentaBO;
import objetosNegocio.BO.IOrdenEntregaBO;
import objetosNegocio.BO.ISolicitudRentaBO;
import objetosNegocio.BO.OrdenEntregaBO;
import Excepciones.NegocioException;
import DAO.IAlmacenTemporal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import DTO_negocio.AccesorioDTO;
import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.CotizacionDTO;
import DTO_negocio.DecisionClienteDTO;
import DTO_negocio.DetalleCotizacionDTO;
import DTO_negocio.OcupacionUnidadDTO;
import DTO_negocio.OrdenEntregaDTO;
import DTO_negocio.RequisitoRentaDTO;
import DTO_negocio.SolicitudRentaDTO;
import DTO_negocio.UnidadFisicaDTO;

/**
 *
 * @author BALAMRUSH
 */
class GestorContratacion {

    private static final String HORARIO_ENTREGA = "antes de las 8:00 AM";
    
    private IAlmacenTemporal almacenTemp;
    private ISolicitudRentaBO solicitudBO;

    
    public GestorContratacion(IAlmacenTemporal almacenTemp, ISolicitudRentaBO solicitudBO){
        this.almacenTemp = almacenTemp;
        this.solicitudBO = solicitudBO;
    }
    
    public boolean registrarDecision(String folio, DecisionClienteDTO decision) throws NegocioException{
        if(folio == null || folio.isBlank() || decision == null){
            throw new NegocioException("");
        }
        
        if(decision.getTipoDecision() == null || decision.getTipoDecision().isBlank()){
            throw new NegocioException("");
        }
        String tipoDecision = decision.getTipoDecision().trim();
        if (!tipoDecision.equalsIgnoreCase("ACEPTA")
                && !tipoDecision.equalsIgnoreCase("ACEPTA PARCIAL")
                && !tipoDecision.equalsIgnoreCase("RECHAZA")
                && !tipoDecision.equalsIgnoreCase("Aceptada")
                && !tipoDecision.equalsIgnoreCase("Rechazada")) {
            return false;
        }
        if (decision.getFechaDecision() == null) {
            decision.setFechaDecision(LocalDate.now());
        }
        CotizacionDTO cotizacion = almacenTemp.buscarCotizacionPorFolio(folio.trim());
        if (cotizacion == null) {
            return false;
        }
        cotizacion.setDecision(decision);
        almacenTemp.actualizarCotizacion(cotizacion);
        return true;
    }
    
    
    public boolean validarCondiciones(String folio, UnidadFisicaDTO unidad) throws NegocioException{
        if (folio == null || folio.isBlank() || unidad == null || unidad.getIdUnidad() == null) {
            return false;
        }
        String folioValidar = folio.trim();
        SolicitudRentaDTO solicitud = solicitudBO.buscarPorFolio(folioValidar);

        if (solicitud == null || solicitud.getCliente() == null || solicitud.getPeriodo() == null) {
            return false;
        }
        LocalDate fechaInicio = solicitud.getPeriodo().getFechaInicio();
        LocalDate fechaFin = solicitud.getPeriodo().getFechaFin();
        
        if (fechaInicio == null || fechaFin == null || fechaFin.isBefore(fechaInicio)) {
            return false;
        }

        CotizacionDTO cotizacion = almacenTemp.buscarCotizacionPorFolio(folioValidar);
        if (cotizacion == null || cotizacion.getDecision() == null) {
            return false;
        }
        if (cotizacion.getDecision().getTipoDecision() == null || !cotizacion.getDecision().getTipoDecision()
                        .equalsIgnoreCase("Aceptada")) {
            return false;
        }
        if (cotizacion.getVigencia() == null || cotizacion.getVigencia().isBefore(LocalDate.now())) {
            return false;
        }
        if (cotizacion.getTotal() == null || cotizacion.getDepositoGarantia() == null) {
            return false;
        }
     
        if (solicitud.getRequisitos() == null) {
            return false;
        }
        for (RequisitoRentaDTO requisito : solicitud.getRequisitos()) {
            if (requisito == null) {
                return false;
            }
            if (Boolean.TRUE.equals(requisito.getEsObligatorio())) {
                String estado = requisito.getEstadoRequisito();
                if (estado == null || estado.isBlank() || estado.equalsIgnoreCase("Pendiente") || estado.equalsIgnoreCase("No cumplido") || estado.equalsIgnoreCase("Rechazado")) {
                    return false;
                }
            }
        }
        
        UnidadFisicaDTO unidadAlmacen = almacenTemp.buscarUnidadPorId(unidad.getIdUnidad());
        if (unidadAlmacen == null || !"Disponible".equalsIgnoreCase( unidadAlmacen.getEstadoUnidad())) {
            return false;
        }
        if (unidadAlmacen.getOcupaciones() != null) {
            for (OcupacionUnidadDTO ocupacion : unidadAlmacen.getOcupaciones()) {
                if (ocupacion == null || ocupacion.getFechaInicio() == null || ocupacion.getFechaFin() == null) {
                    continue;
                }
                boolean seCruzan = !fechaFin.isBefore(ocupacion.getFechaInicio()) && !fechaInicio.isAfter(ocupacion.getFechaFin());
                if (seCruzan && !"Cancelada".equalsIgnoreCase( ocupacion.getEstadoOcupacion()) && !"Finalizada".equalsIgnoreCase(  ocupacion.getEstadoOcupacion())) {
                    return false;
                }
            }
        }
        return true;          
    }
    
    public ContratacionRentaDTO crearContratacion( String folio, UnidadFisicaDTO unidad) throws NegocioException{
        if (!validarCondiciones(folio, unidad)) {
            return null;
        }
        ContratacionRentaDTO existente = almacenTemp.buscarContratacionPorFolio(folio);
        if (existente != null) {
            return existente;
        }
        SolicitudRentaDTO solicitud = solicitudBO.buscarPorFolio(folio);
        CotizacionDTO cotizacion = almacenTemp.buscarCotizacionPorFolio(folio);
        ContratacionRentaDTO contratacion = new ContratacionRentaDTO();
        contratacion.setFolioSolicitud(folio);
        contratacion.setFechaFormalizacion(LocalDate.now());
        contratacion.setFechaInicio(solicitud.getPeriodo().getFechaInicio());
        contratacion.setFechaFin(solicitud.getPeriodo().getFechaFin());
        contratacion.setTarifaAcordada(cotizacion.getTotal());
        contratacion.setDepositoGarantia(cotizacion.getDepositoGarantia());
        contratacion.setEstado("Formalizada");
        contratacion.setCondicionesAcordadas("Cotización aceptada.");
        contratacion.setCliente(solicitud.getCliente());
        contratacion.setUnidad(unidad);
        List<AccesorioDTO> accesorios = new ArrayList<>();
        if (cotizacion.getDetalles() != null) {
            for (DetalleCotizacionDTO detalle : cotizacion.getDetalles()) {
                if (detalle.getAccesorio() != null) {
                    accesorios.add(detalle.getAccesorio());
                }
            }
        }
        contratacion.setAccesorios(accesorios);
        return almacenTemp.registrarContratacion(contratacion);
    }
    
     public OrdenEntregaDTO construirOrden( ContratacionRentaDTO contratacion, LocalDate fechaEntrega, String horario, String direccionEntrega) throws NegocioException{
         if(contratacion == null || fechaEntrega == null || horario == null || direccionEntrega == null){
             throw new NegocioException("");
         }
         if (fechaEntrega.isBefore(contratacion.getFechaInicio())
                || fechaEntrega.isAfter(contratacion.getFechaFin())) {
            return null;
        }
        OrdenEntregaDTO orden = new OrdenEntregaDTO();
        orden.setFolioSolicitud(contratacion.getFolioSolicitud());
        orden.setFechaGeneracion(LocalDate.now());
        orden.setFechaEntrega(fechaEntrega);
        orden.setHorario(horario);
        orden.setDireccionEntrega(direccionEntrega);
        orden.setEstadoOrden("Pendiente");
        return orden;
     }
     
     public OrdenEntregaDTO guardarOrden(OrdenEntregaDTO orden) {

        if (orden == null || orden.getFolioSolicitud() == null) {
            return null;
        }
        ContratacionRentaDTO contratacion = almacenTemp.buscarContratacionPorFolio(orden.getFolioSolicitud());
        if (contratacion == null) {
            return null;
        }
        orden.setIdOrdenEntrega(contratacion.getIdContratacion());
        contratacion.setOrdenEntrega(orden);
        almacenTemp.actualizarContratacion(contratacion);
        return orden;
    }
     
     public ContratacionRentaDTO registarContratacion(ContratacionRentaDTO contratacion) throws NegocioException{
         if(contratacion == null || contratacion.getFolioSolicitud() == null || contratacion.getFolioSolicitud().isBlank() || contratacion.getEstado() == null || contratacion.getEstado().isBlank()){
             throw new NegocioException("");
         }
         ContratacionRentaDTO existente = almacenTemp.buscarContratacionPorFolio(contratacion.getFolioSolicitud().trim());
         
         if(existente != null ){
             throw new NegocioException("La contratacion que intenta agregar ya existe.");
         }
         
         return almacenTemp.registrarContratacion(contratacion);
     }

    public List<AccesorioDTO> accesoriosAceptados(String tipoDecision, List<AccesorioDTO> propuestos) {
        List<AccesorioDTO> aceptados = new ArrayList<>();
        String decision = tipoDecision == null ? "" : tipoDecision.trim().toUpperCase();
        if (propuestos == null || (!"ACEPTA".equals(decision) && !"ACEPTA PARCIAL".equals(decision))) {
            return aceptados;
        }
        for (AccesorioDTO accesorio : propuestos) {
            if (accesorio != null && ("ACEPTA".equals(decision) || Boolean.TRUE.equals(accesorio.getEsObligatorio()))) {
                aceptados.add(accesorio);
            }
        }
        return aceptados;
    }

    public String estadoContratacion(String tipoDecision) {
        String decision = tipoDecision == null ? "" : tipoDecision.trim().toUpperCase();
        if ("RECHAZA".equals(decision)) {
            return "RECHAZADA";
        }
        if ("NO ACEPTA INDISPENSABLE".equals(decision)) {
            return "PENDIENTE POR ACCESORIO";
        }
        return "POR VERIFICAR";
    }

    public OrdenEntregaDTO crearOrdenEntrega(SolicitudRentaDTO solicitud, ContratacionRentaDTO contratacion) throws NegocioException {
        if (solicitud == null || solicitud.getPeriodo() == null || contratacion == null) {
            throw new NegocioException("La solicitud y la contratación son necesarias para generar la orden.");
        }
        LocalDate fechaEntrega = solicitud.getPeriodo().getFechaInicio();
        if (fechaEntrega == null || solicitud.getDireccionObra() == null || solicitud.getDireccionObra().isBlank()) {
            throw new NegocioException("La fecha y la dirección de entrega son necesarias.");
        }
        OrdenEntregaDTO orden = construirOrden(contratacion, fechaEntrega, HORARIO_ENTREGA, solicitud.getDireccionObra());
        if (orden == null) {
            throw new NegocioException("La fecha de entrega queda fuera del periodo de contratación.");
        }
        orden.setFolioSolicitud(solicitud.getFolio());
        orden.setEstadoOrden("Finalizada");
        return orden;
    }
    
}
