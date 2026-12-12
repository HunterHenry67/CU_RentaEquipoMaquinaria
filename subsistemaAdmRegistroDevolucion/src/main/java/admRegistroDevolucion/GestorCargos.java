package admRegistroDevolucion;

import DTO_negocio.CargosAdicionalesDTO;
import DTO_negocio.DañoDTO;
import DTO_negocio.DetalleCargosAdicionalesDTO;
import DTO_negocio.DevolucionDTO;
import DTO_negocio.RevisionAccesorioDTO;
import Excepciones.NegocioException;
import java.util.ArrayList;
import java.util.List;
import objetosNegocio.BO.ICargosAdicionalesBO;

class GestorCargos {

    static final double IVA = 0.16;
    static final String RETRASO = "Retraso en la devolución";
    static final String DAÑO = "Daño en el equipo";
    static final String REPOSICION = "Reposición de accesorio";

    private final ICargosAdicionalesBO cargosAdicionalesBO;
    private final List<CargosAdicionalesDTO> cargosTemporales = new ArrayList<>();

    GestorCargos(ICargosAdicionalesBO cargosAdicionalesBO) {
        this.cargosAdicionalesBO = cargosAdicionalesBO;
    }

    CargosAdicionalesDTO determinarCargos(DevolucionDTO devolucion, Double tarifaAcordada, List<DañoDTO> daños,
            List<RevisionAccesorioDTO> accesoriosConCargo) {
        List<DetalleCargosAdicionalesDTO> detalles = new ArrayList<>();
        if (devolucion.getDiasRetraso() != null && devolucion.getDiasRetraso() > 0) {
            detalles.add(cargoPorRetraso(devolucion.getDiasRetraso(), tarifaAcordada));
        }
        detalles.addAll(cargosPorDaños(daños));
        detalles.addAll(cargosPorAccesorios(accesoriosConCargo));
        CargosAdicionalesDTO cargos = calcularTotal(detalles);
        cargos.setConfirmados(false);
        guardarTemporal(devolucion.getFolio(), cargos);
        return cargos;
    }

    boolean confirmar(String folio) throws NegocioException {
        CargosAdicionalesDTO cargos = obtenerCargos(folio);
        if (cargos == null) {
            throw new NegocioException("Primero se deben determinar los cargos");
        }
        cargos.setConfirmados(true);
        return guardarTemporal(cargos.getFolio(), cargos);
    }

    CargosAdicionalesDTO obtenerCargos(String folio) {
        if (folio != null) {
            for (CargosAdicionalesDTO cargos : cargosTemporales) {
                if (folio.trim().equalsIgnoreCase(cargos.getFolio())) {
                    return cargos;
                }
            }
        }
        return null;
    }

    boolean guardar(String folio) {
        CargosAdicionalesDTO cargos = obtenerCargos(folio);
        return cargos != null && cargosAdicionalesBO.registrarCargos(cargos);
    }

    DetalleCargosAdicionalesDTO cargoPorRetraso(Integer diasRetraso, Double tarifaAcordada) {
        double tarifa = tarifaAcordada == null ? 0 : tarifaAcordada;
        String detalle = String.format("%d %s de retraso × $%,.2f por día", diasRetraso,
                diasRetraso == 1 ? "día" : "días", tarifa);
        double importe = Math.round(diasRetraso * tarifa * 100) / 100.0;
        return new DetalleCargosAdicionalesDTO(null, RETRASO, detalle, importe);
    }

    List<DetalleCargosAdicionalesDTO> cargosPorDaños(List<DañoDTO> daños) {
        List<DetalleCargosAdicionalesDTO> detalles = new ArrayList<>();
        if (daños != null) {
            for (DañoDTO daño : daños) {
                double costo = Math.round(daño.getCostoEstimado() * 100) / 100.0;
                detalles.add(new DetalleCargosAdicionalesDTO(null, DAÑO,
                        daño.getPuntoRevision() + ": " + daño.getDescripcion(), costo));
            }
        }
        return detalles;
    }

    List<DetalleCargosAdicionalesDTO> cargosPorAccesorios(List<RevisionAccesorioDTO> accesorios) {
        List<DetalleCargosAdicionalesDTO> detalles = new ArrayList<>();
        if (accesorios != null) {
            for (RevisionAccesorioDTO revision : accesorios) {
                double costo = revision.getCostoReposicion() == null ? 0 : revision.getCostoReposicion();
                detalles.add(new DetalleCargosAdicionalesDTO(null, REPOSICION, revision.getAccesorio().getNombre(),
                        Math.round(costo * 100) / 100.0));
            }
        }
        return detalles;
    }

    CargosAdicionalesDTO calcularTotal(List<DetalleCargosAdicionalesDTO> detalles) {
        double subtotal = 0;
        for (DetalleCargosAdicionalesDTO detalle : detalles) {
            subtotal += detalle.getImporte();
        }
        subtotal = Math.round(subtotal * 100) / 100.0;
        double iva = Math.round(subtotal * IVA * 100) / 100.0;
        CargosAdicionalesDTO cargos = new CargosAdicionalesDTO();
        cargos.setSubtotal(subtotal);
        cargos.setIva(iva);
        cargos.setTotal(Math.round((subtotal + iva) * 100) / 100.0);
        cargos.setDetalles(detalles);
        return cargos;
    }

    boolean guardarTemporal(String folio, CargosAdicionalesDTO cargos) {
        if (folio == null || cargos == null) {
            return false;
        }
        cargos.setFolio(folio.trim());
        cargosTemporales.removeIf(
                anteriores -> anteriores != cargos && folio.trim().equalsIgnoreCase(anteriores.getFolio()));
        if (!cargosTemporales.contains(cargos)) {
            cargosTemporales.add(cargos);
        }
        return true;
    }

    boolean quitarTemporal(String folio) {
        return folio != null && cargosTemporales.removeIf(cargos -> folio.trim().equalsIgnoreCase(cargos.getFolio()));
    }
}
