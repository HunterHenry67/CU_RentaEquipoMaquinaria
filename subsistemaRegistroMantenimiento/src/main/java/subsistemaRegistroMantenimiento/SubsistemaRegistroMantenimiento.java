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
 * Fachada del subsistema: recibe cada petición y se la pasa al gestor que le toca. No guarda datos ni conoce a los
 * objetos de negocio.
 */
public class SubsistemaRegistroMantenimiento implements ISubsistemaRegistroMantenimiento {

    private final GestorUnidades gestorUnidades;
    private final GestorMantenimiento gestorMantenimiento;

    public SubsistemaRegistroMantenimiento() {
        this.gestorUnidades = new GestorUnidades();
        this.gestorMantenimiento = new GestorMantenimiento();
    }

    @Override
    public List<UnidadFisicaDTO> buscarUnidades(String estado, String nombreEquipo) {
        return gestorUnidades.buscarUnidades(estado, nombreEquipo);
    }

    @Override
    public ResultadoSeleccionDTO seleccionarUnidad(Long idUnidad) {
        return gestorUnidades.seleccionarUnidad(idUnidad);
    }

    @Override
    public MantenimientoDTO abrirMantenimiento(MantenimientoDTO mantenimiento) throws NegocioException {
        return gestorMantenimiento.abrirMantenimiento(mantenimiento);
    }

    @Override
    public List<DetalleDanioDTO> consultarDanosPorAtender(Long idUnidad) {
        return gestorMantenimiento.consultarDanosPorAtender(idUnidad);
    }

    @Override
    public TrabajoMantenimientoDTO guardarTrabajo(Long idUnidad, TrabajoMantenimientoDTO trabajo) throws NegocioException {
        return gestorMantenimiento.guardarTrabajo(idUnidad, trabajo);
    }

    @Override
    public CondicionOperativaDTO obtenerCondicionOperativa(Long idUnidad) {
        return gestorMantenimiento.obtenerCondicionOperativa(idUnidad);
    }

    @Override
    public MantenimientoDTO registrarMantenimiento(MantenimientoDTO mantenimiento, String nuevoEstado)
            throws NegocioException {
        return gestorMantenimiento.registrarMantenimiento(mantenimiento, nuevoEstado);
    }
}
