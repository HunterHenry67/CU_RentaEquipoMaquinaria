package admRegistroDevolucion;

import DTO_negocio.CargosAdicionalesDTO;
import DTO_negocio.CondicionesEquipoDTO;
import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.DañoDTO;
import DTO_negocio.DevolucionDTO;
import DTO_negocio.EquipoPorVerificarDTO;
import DTO_negocio.ResumenDevolucionDTO;
import DTO_negocio.RevisionAccesorioDTO;
import Excepciones.NegocioException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface IadmRegistroDevolucion {

    List<ContratacionRentaDTO> buscarRentasActivas(String folio, String nombre);

    DevolucionDTO registrarDevolucion(String folio, LocalDate fechaDevolucion, LocalTime horaDevolucion)
            throws NegocioException;

    List<EquipoPorVerificarDTO> buscarEquiposPorVerificar(String folio, String nombreEquipo, String numeroEconomico)
            throws NegocioException;

    CondicionesEquipoDTO registrarCondiciones(String folio, String numeroEconomico, CondicionesEquipoDTO condiciones)
            throws NegocioException;

    DañoDTO registrarDaño(String folio, String numeroEconomico, String puntoRevision, String descripcion,
            Double costoEstimado, String responsable) throws NegocioException;

    RevisionAccesorioDTO registrarAccesorioFaltante(String folio, String numeroEconomico, Long idAccesorio,
            String estadoAccesorio, LocalDate fechaCompromiso) throws NegocioException;

    CargosAdicionalesDTO determinarCargos(String folio) throws NegocioException;

    boolean confirmarCargos(String folio) throws NegocioException;

    ResumenDevolucionDTO obtenerResumenDevolucion(String folio) throws NegocioException;

    boolean cerrarDevolucion(String folio, String estadoUnidad, String estadoPago) throws NegocioException;
}
