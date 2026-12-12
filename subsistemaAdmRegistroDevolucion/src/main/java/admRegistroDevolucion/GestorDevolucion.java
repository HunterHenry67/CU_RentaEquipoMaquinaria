package admRegistroDevolucion;

import DTO_negocio.AccesorioDTO;
import DTO_negocio.CargosAdicionalesDTO;
import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.DañoDTO;
import DTO_negocio.DevolucionDTO;
import DTO_negocio.ResumenDevolucionDTO;
import DTO_negocio.UnidadFisicaDTO;
import DTO_negocio.UnidadRentadaDTO;
import Excepciones.NegocioException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import objetosNegocio.BO.IContratacionRentaBO;
import objetosNegocio.BO.IDevolucionBO;
import objetosNegocio.BO.IEquipoBO;
import objetosNegocio.BO.IUnidadFisicaBO;

class GestorDevolucion {

    static final String EN_PROCESO = "EN PROCESO";
    static final String CERRADA = "CERRADA";
    static final String PENDIENTE_DE_PAGO = "PENDIENTE DE PAGO";
    static final String PAGADA = "PAGADA";
    static final String DISPONIBLE = "DISPONIBLE";
    static final String MANTENIMIENTO = "MANTENIMIENTO";
    static final String FORMALIZADA = "FORMALIZADA";

    private final IContratacionRentaBO contratacionRentaBO;
    private final IDevolucionBO devolucionBO;
    private final IUnidadFisicaBO unidadFisicaBO;
    private final IEquipoBO equipoBO;
    private final List<DevolucionDTO> devolucionesTemporales = new ArrayList<>();

    GestorDevolucion(IContratacionRentaBO contratacionRentaBO, IDevolucionBO devolucionBO, IUnidadFisicaBO unidadFisicaBO,
            IEquipoBO equipoBO) {
        this.contratacionRentaBO = contratacionRentaBO;
        this.devolucionBO = devolucionBO;
        this.unidadFisicaBO = unidadFisicaBO;
        this.equipoBO = equipoBO;
    }

    List<ContratacionRentaDTO> buscarRentasActivas(String folio, String nombre) {
        return contratacionRentaBO.buscarRentasActivas(folio, nombre);
    }

    ContratacionRentaDTO obtenerRenta(String folio) throws NegocioException {
        ContratacionRentaDTO renta = contratacionRentaBO.obtenerPorFolio(folio);
        if (renta == null) {
            throw new NegocioException("La renta no existe");
        }
        return renta;
    }

    DevolucionDTO crearDevolucion(ContratacionRentaDTO renta, LocalDate fechaDevolucion, LocalTime horaDevolucion) {
        DevolucionDTO devolucion = new DevolucionDTO();
        devolucion.setFolio(renta.getFolio());
        devolucion.setFechaDevolucion(fechaDevolucion);
        devolucion.setHoraDevolucion(horaDevolucion);
        devolucion.setDiasRetraso(calcularDiasRetraso(renta.getFechaFin(), fechaDevolucion));
        devolucion.setEstadoDevolucion(EN_PROCESO);
        devolucion.setEstadoPago(PENDIENTE_DE_PAGO);
        devolucion.setContratacion(renta);
        guardarTemporal(devolucion);
        return devolucion;
    }

    DevolucionDTO obtenerDevolucion(String folio) throws NegocioException {
        if (folio != null) {
            for (DevolucionDTO devolucion : devolucionesTemporales) {
                if (folio.trim().equalsIgnoreCase(devolucion.getFolio())) {
                    return devolucion;
                }
            }
        }
        throw new NegocioException("No hay una devolución en proceso para el folio");
    }

    boolean actualizarEstado(String folio, String estadoDevolucion, String estadoPago) {
        for (DevolucionDTO devolucion : devolucionesTemporales) {
            if (folio != null && folio.trim().equalsIgnoreCase(devolucion.getFolio())) {
                devolucion.setEstadoDevolucion(estadoDevolucion);
                devolucion.setEstadoPago(estadoPago);
                return true;
            }
        }
        return false;
    }

    String determinarEstadoUnidad(List<DañoDTO> daños) {
        return daños == null || daños.isEmpty() ? DISPONIBLE : MANTENIMIENTO;
    }

    ResumenDevolucionDTO armarResumen(DevolucionDTO devolucion, CargosAdicionalesDTO cargos, List<AccesorioDTO> accesorios,
            String estadoUnidad) {
        return new ResumenDevolucionDTO(devolucion, cargos, accesorios, estadoUnidad);
    }

    boolean cerrar(DevolucionDTO devolucion, String estadoUnidad, String estadoPago,
            List<AccesorioDTO> accesoriosDevueltos) {
        boolean estadoActualizado = actualizarEstado(devolucion.getFolio(), CERRADA, estadoPago);
        boolean registrada = devolucionBO.registrarDevolucion(devolucion) != null;
        boolean unidadesActualizadas = true;
        for (UnidadRentadaDTO unidadRentada : devolucion.getContratacion().getUnidadesRentadas()) {
            unidadesActualizadas = actualizarUnidad(unidadRentada.getUnidad(), estadoUnidad) && unidadesActualizadas;
        }
        boolean reintegrados = reintegrarAccesorios(accesoriosDevueltos);
        boolean rentaCerrada = contratacionRentaBO.actualizarEstado(devolucion.getContratacion().getIdContratacion(),
                CERRADA);
        return estadoActualizado && registrada && unidadesActualizadas && reintegrados && rentaCerrada;
    }

    boolean puedeDevolverse(ContratacionRentaDTO renta) {
        if (renta == null || !FORMALIZADA.equals(renta.getEstado())) {
            return false;
        }
        for (DevolucionDTO devolucion : devolucionesTemporales) {
            if (renta.getFolio() != null && renta.getFolio().equalsIgnoreCase(devolucion.getFolio())) {
                return false;
            }
        }
        return true;
    }

    Integer calcularDiasRetraso(LocalDate fechaFin, LocalDate fechaDevolucion) {
        if (fechaFin == null || fechaDevolucion == null) {
            return 0;
        }
        return (int) Math.max(0, ChronoUnit.DAYS.between(fechaFin, fechaDevolucion));
    }

    boolean actualizarUnidad(UnidadFisicaDTO unidad, String estadoUnidad) {
        return unidad != null && unidadFisicaBO.actualizarEstado(unidad.getIdUnidad(), estadoUnidad);
    }

    boolean reintegrarAccesorios(List<AccesorioDTO> accesorios) {
        return equipoBO.reintegrarAccesorios(accesorios);
    }

    boolean guardarTemporal(DevolucionDTO devolucion) {
        if (devolucion == null) {
            return false;
        }
        quitarTemporal(devolucion.getFolio());
        return devolucionesTemporales.add(devolucion);
    }

    boolean quitarTemporal(String folio) {
        return folio != null
                && devolucionesTemporales.removeIf(devolucion -> folio.trim().equalsIgnoreCase(devolucion.getFolio()));
    }
}
