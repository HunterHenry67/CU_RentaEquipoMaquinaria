/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admContratacionRenta;

import objetosNegocio.BO.ICotizacionBO;
import Excepciones.NegocioException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import DTO_negocio.AccesorioDTO;
import DTO_negocio.CondicionesRentaDTO;
import DTO_negocio.CotizacionDTO;
import DTO_negocio.DetalleCotizacionDTO;
import DTO_negocio.EquipoDTO;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.RequisitoRentaDTO;

/**
 *
 * @author BALAMRUSH
 */
class GestorCotizacion {

    private static final double IVA = 0.16;
    private static final int DIAS_VIGENCIA = 15;

    private ICotizacionBO cotizacionBO;
    private final Map<String, CotizacionDTO> cotizacionesTemporales = new HashMap<>();

    public GestorCotizacion(ICotizacionBO cotizacionBO) {
        this.cotizacionBO = cotizacionBO;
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

    public CondicionesRentaDTO determinarCondiciones(EquipoDTO equipo, PeriodoSolicitadoDTO periodo, List<AccesorioDTO> accesorios) throws NegocioException {
        if (equipo == null) {
            throw new NegocioException("La solicitud no tiene un equipo propuesto para cotizar.");
        }
        if (!validarPeriodo(periodo)) {
            throw new NegocioException("El periodo de renta no es válido.");
        }
        int diasRenta = (int) ChronoUnit.DAYS.between(periodo.getFechaInicio(), periodo.getFechaFin()) + 1;
        List<AccesorioDTO> propuestos = new ArrayList<>();
        if (accesorios != null) {
            for (AccesorioDTO accesorio : accesorios) {
                if (accesorio != null) {
                    propuestos.add(accesorio);
                }
            }
        }
        return new CondicionesRentaDTO(equipo, diasRenta, propuestos);
    }

    public boolean validarPeriodo(PeriodoSolicitadoDTO periodo) {
        return periodo != null && periodo.getFechaInicio() != null && periodo.getFechaFin() != null
                && !periodo.getFechaFin().isBefore(periodo.getFechaInicio());
    }

    public List<DetalleCotizacionDTO> calcularDetalle(CondicionesRentaDTO condiciones) throws NegocioException {
        if (condiciones == null || condiciones.getEquipo() == null || condiciones.getDiasRenta() == null || condiciones.getDiasRenta() <= 0) {
            throw new NegocioException("Las condiciones de la renta no son válidas.");
        }
        List<DetalleCotizacionDTO> detalles = new ArrayList<>();
        detalles.add(detalleDeEquipo(condiciones.getEquipo(), condiciones.getDiasRenta()));
        if (condiciones.getAccesorios() != null) {
            for (AccesorioDTO accesorio : condiciones.getAccesorios()) {
                detalles.add(detalleDeAccesorio(accesorio));
            }
        }
        return detalles;
    }

    public DetalleCotizacionDTO detalleDeEquipo(EquipoDTO equipo, int diasRenta) throws NegocioException {
        if (equipo.getCostoDiario() == null) {
            throw new NegocioException("El equipo " + equipo.getModelo() + " no tiene costo diario registrado.");
        }
        double importe = redondear(equipo.getCostoDiario() * diasRenta);
        return new DetalleCotizacionDTO("Equipo", equipo.getModelo(), diasRenta, equipo.getCostoDiario(), importe, equipo, null);
    }

    public DetalleCotizacionDTO detalleDeAccesorio(AccesorioDTO accesorio) throws NegocioException {
        if (accesorio.getCostoRenta() == null) {
            throw new NegocioException("El accesorio " + accesorio.getNombre() + " no tiene costo de renta registrado.");
        }
        return new DetalleCotizacionDTO("Accesorio", accesorio.getNombre(), 1, accesorio.getCostoRenta(), accesorio.getCostoRenta(), null, accesorio);
    }

    public CotizacionDTO calcularTotal(List<DetalleCotizacionDTO> detalles) {
        double subtotal = 0;
        if (detalles != null) {
            for (DetalleCotizacionDTO detalle : detalles) {
                if (detalle != null && detalle.getImporte() != null) {
                    subtotal += detalle.getImporte();
                }
            }
        }
        subtotal = redondear(subtotal);
        double iva = redondear(subtotal * IVA);
        LocalDate emision = LocalDate.now();
        return new CotizacionDTO(null, emision, emision.plusDays(DIAS_VIGENCIA), subtotal, iva, redondear(subtotal + iva),
                detalles == null ? new ArrayList<>() : detalles, null);
    }

    public CotizacionDTO guardar(String folio, CotizacionDTO cotizacion) throws NegocioException {
        if (folio == null || folio.isBlank() || cotizacion == null) {
            throw new NegocioException("No se pudo guardar correctamente la cotización.");
        }
        CotizacionDTO registrada = cotizacionBO.registrarCotizacion(folio.trim(), cotizacion);
        if (registrada == null || !guardarTemporal(folio.trim(), registrada)) {
            throw new NegocioException("No se pudo guardar correctamente la cotización.");
        }
        return registrada;
    }

    public boolean guardarTemporal(String folio, CotizacionDTO cotizacion) {
        if (folio == null || folio.isBlank() || cotizacion == null) {
            return false;
        }
        cotizacionesTemporales.put(folio, cotizacion);
        return true;
    }

    public CotizacionDTO obtenerCotizacion(String folio) {
        if (folio == null || folio.isBlank()) {
            return null;
        }
        return cotizacionesTemporales.get(folio.trim());
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
