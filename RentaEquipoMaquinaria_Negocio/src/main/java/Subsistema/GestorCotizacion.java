/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Subsistema;

/**
 *
 * @author BALAMRUSH
 */
import BOs.ISolicitudRentaBO;
import Excepciones.NegocioException;
import almacentemporal.IAlmacenTemporal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import objetosdto.AccesorioDTO;
import objetosdto.CotizacionDTO;
import objetosdto.DetalleCotizacionDTO;
import objetosdto.EquipoDTO;
import objetosdto.EquipoSolicitadoDTO;
import objetosdto.RequisitoRentaDTO;
import objetosdto.SolicitudRentaDTO;

public class GestorCotizacion {

    private static final double IVA = 0.16;

    private ISolicitudRentaBO solicitudBO;
    private IAlmacenTemporal almacenTemporal;

    public GestorCotizacion(IAlmacenTemporal almacenTemporal, ISolicitudRentaBO solicitudBO) {
        this.almacenTemporal = almacenTemporal;
        this.solicitudBO = solicitudBO;
    }
    // Este método está pendiente para quien lo vaya a hacer: TODO
    public CotizacionDTO generarCotizacion(SolicitudRentaDTO solicitud, List<AccesorioDTO> accesorios) throws NegocioException {
        if (solicitud == null || solicitud.getPeriodo() == null || solicitud.getPeriodo().getDiasRenta() == null || solicitud.getEquiposSolicitados() == null || solicitud.getEquiposSolicitados().isEmpty()) {
            throw new NegocioException("La solcitud no tiene los datos suficientes para generar la cotizacion.");
        }

        EquipoSolicitadoDTO solicitado = solicitud.getEquiposSolicitados().get(0);

        if (solicitado == null || solicitado.getEvaluacion() == null || solicitado.getEvaluacion().getRecomendado() == null) {
            throw new NegocioException("No hay un equipo recomendado para cotizar.");
        }
        return null;
        
    }

    public double tarifaDiaria(EquipoDTO equipo) {
        if (equipo == null || equipo.getCostoDiario() == null || equipo.getCostoDiario() <= 0) {
            String modelo = equipo == null ? "seleccionado" : equipo.getModelo();
            throw new IllegalStateException("El equipo " + modelo + " no tiene una tarifa registrada.");
        }
        return equipo.getCostoDiario();
    }

    public CotizacionDTO calcularCotizacion(String folio, EquipoDTO equipo, int dias, List<AccesorioDTO> accesorios) {
        if (folio == null || folio.isBlank() || equipo == null || dias <= 0) {
            throw new IllegalArgumentException("El folio, el equipo y los días de renta son necesarios para cotizar.");
        }
        double tarifa = tarifaDiaria(equipo);
        double subtotal = tarifa * dias;
        List<DetalleCotizacionDTO> detalles = new ArrayList<>();
        detalles.add(new DetalleCotizacionDTO("Equipo", equipo.getModelo(), dias, tarifa, subtotal, equipo, null));
        if (accesorios != null) {
            for (AccesorioDTO accesorio : accesorios) {
                if (accesorio == null) {
                    continue;
                }
                double costo = accesorio.getCostoRenta() == null ? 0 : accesorio.getCostoRenta();
                detalles.add(new DetalleCotizacionDTO("Accesorio", accesorio.getNombre(), 1, costo, costo, null, accesorio));
                subtotal += costo;
            }
        }
        double iva = subtotal * IVA;
        CotizacionDTO cotizacion = new CotizacionDTO(null, LocalDate.now(), null, subtotal, iva, subtotal + iva, detalles, null);
        cotizacion.setFolioSolicitud(folio.trim());
        return cotizacion;
    }

    public Double depositoGarantia(List<RequisitoRentaDTO> requisitos) {
        Double deposito = null;
        if (requisitos == null) {
            return null;
        }
        for (RequisitoRentaDTO requisito : requisitos) {
            if (requisito != null && requisito.getMonto() != null) {
                deposito = requisito.getMonto();
            }
        }
        return deposito;
    }

    public List<DetalleCotizacionDTO> calcularDetalle(SolicitudRentaDTO solicitud) throws NegocioException {

        if (solicitud == null || solicitud.getPeriodo() == null) {
            throw new NegocioException("La solicitud no es valida.");
        }

        if (solicitud.getEquiposSolicitados() == null || solicitud.getEquiposSolicitados().isEmpty()) {
            throw new NegocioException("La solicitud no tiene equipos.");
        }

        LocalDate inicio = solicitud.getPeriodo().getFechaInicio();
        LocalDate fin = solicitud.getPeriodo().getFechaFin();

        if (inicio == null || fin == null || fin.isBefore(inicio)) {
            throw new NegocioException("El periodo de renta no es valido.");
        }

        int dias = (int) ChronoUnit.DAYS.between(inicio, fin) + 1;

        List<DetalleCotizacionDTO> detalles = new ArrayList<>();

        for (EquipoSolicitadoDTO solicitado : solicitud.getEquiposSolicitados()) {

            if (solicitado == null || solicitado.getEvaluacion() == null || solicitado.getEvaluacion().getRecomendado() == null) {
                throw new NegocioException("Hay equipos sin evaluar.");
            }

            EquipoDTO equipo = solicitado.getEvaluacion().getRecomendado();

            if (equipo.getCostoDiario() == null) {
                throw new NegocioException("El equipo no tiene costo diario.");
            }

            int cantidad = 1;

            if (solicitado.getCantidad() != null && solicitado.getCantidad() > 0) {
                cantidad = solicitado.getCantidad();
            }

            double importe = equipo.getCostoDiario() * dias * cantidad;

            DetalleCotizacionDTO detalle = new DetalleCotizacionDTO("Equipo", equipo.getModelo(), dias * cantidad, equipo.getCostoDiario(), importe, equipo, null);

            detalles.add(detalle);

            if (equipo.getAccesorios() != null) {

                for (AccesorioDTO accesorio : equipo.getAccesorios()) {

                    if (accesorio == null) {
                        continue;
                    }

                    if (accesorio.getCostoRenta() == null) {
                        throw new NegocioException("El accesorio no tiene costo de renta.");
                    }

                    double costo = accesorio.getCostoRenta() * cantidad;

                    DetalleCotizacionDTO detalleAccesorio = new DetalleCotizacionDTO("Accesorio", accesorio.getNombre(), cantidad, accesorio.getCostoRenta(), costo, null, accesorio);

                    detalles.add(detalleAccesorio);
                }
            }
        }

        return detalles;
    }

    public double calcularTotal(List<DetalleCotizacionDTO> detalles) {

        double subtotal = 0;

        if (detalles == null) {
            return 0;
        }

        for (DetalleCotizacionDTO detalle : detalles) {

            if (detalle != null && detalle.getImporte() != null) {
                subtotal += detalle.getImporte();
            }
        }

        double iva = subtotal * 0.16;

        return subtotal + iva;
    }

    public CotizacionDTO guardar(String folio, CotizacionDTO cotizacion) throws NegocioException {

        if (folio == null || folio.isBlank()) {
            throw new NegocioException("El folio no es valido.");
        }

        if (cotizacion == null) {
            throw new NegocioException("La cotizacion no es valida.");
        }

        SolicitudRentaDTO solicitud = solicitudBO.buscarPorFolio(folio);

        if (solicitud == null) {
            throw new NegocioException("La solicitud no existe.");
        }

        CotizacionDTO existente = almacenTemporal.buscarCotizacionPorFolio(folio);

        if (existente != null) {
            throw new NegocioException("La solicitud ya tiene una cotizacion.");
        }

        cotizacion.setFolioSolicitud(folio);

        if (cotizacion.getFechaEmision() == null) {
            cotizacion.setFechaEmision(LocalDate.now());
        }

        return almacenTemporal.registrarCotizacion(cotizacion);
    }

    public CotizacionDTO determinarCondiciones(EquipoDTO equipo, int diasRenta, String tipoSuelo) throws NegocioException {

        if (equipo == null) {
            throw new NegocioException("El equipo no es valido.");
        }

        if (diasRenta <= 0) {
            throw new NegocioException("Los dias de renta no son validos.");
        }

        if (tipoSuelo == null || tipoSuelo.isBlank()) {
            throw new NegocioException("Debe indicar el tipo de suelo.");
        }

        return null;
    }
}
