package subsistemaRegistroMantenimiento;

import Excepciones.NegocioException;
import DTO_negocio.CondicionOperativaDTO;
import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.MantenimientoDTO;
import DTO_negocio.ResultadoSeleccionDTO;
import DTO_negocio.TrabajoMantenimientoDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.util.List;

/**
 * Lo que el control de aplicación le pide al subsistema de registro de mantenimiento.
 */
public interface ISubsistemaRegistroMantenimiento {

    List<UnidadFisicaDTO> buscarUnidades(String estado, String nombreEquipo);

    ResultadoSeleccionDTO seleccionarUnidad(Long idUnidad);

    MantenimientoDTO abrirMantenimiento(MantenimientoDTO mantenimiento) throws NegocioException;

    List<DetalleDanioDTO> consultarDanosPorAtender(Long idUnidad);

    TrabajoMantenimientoDTO guardarTrabajo(Long idUnidad, TrabajoMantenimientoDTO trabajo) throws NegocioException;

    CondicionOperativaDTO obtenerCondicionOperativa(Long idUnidad);

    MantenimientoDTO registrarMantenimiento(MantenimientoDTO mantenimiento, String nuevoEstado) throws NegocioException;
}
