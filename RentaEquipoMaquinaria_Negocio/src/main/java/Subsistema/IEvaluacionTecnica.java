package Subsistema;

import Excepciones.NegocioException;
import java.util.List;
import objetosdto.AccesorioDTO;
import objetosdto.EquipoDTO;
import objetosdto.EvaluacionTecnicaDTO;
import objetosdto.RequerimientoTecnicoDTO;

public interface IEvaluacionTecnica {
    List<EquipoDTO> buscarEquipoCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException;
    boolean agregarEquipoEvaluacion(String folio, EquipoDTO equipo, boolean esRecomendado) throws NegocioException;
    List<EquipoDTO> obtenerAccesoriosDisponibles(String folio) throws NegocioException;
    boolean registrarSeleccionAccesorios(String folio, List<AccesorioDTO> accesorios) throws NegocioException;
    EvaluacionTecnicaDTO terminarEvaluacion(String folio) throws NegocioException;
}
