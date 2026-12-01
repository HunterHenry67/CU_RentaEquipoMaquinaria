/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.EvaluacionTecnicaDTO;
import objetosNegocio.mappers.EvaluacionTecnicaMapper;

public class EvaluacionTecnicaBO implements IEvaluacionTecnicaBO {

    private final IAlmacenTemporal almacen;

    public EvaluacionTecnicaBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public EvaluacionTecnicaDTO registrarEvaluacion(EvaluacionTecnicaDTO evaluacion) {
        if (evaluacion == null || evaluacion.getFolioSolicitud() == null) {
            return null;
        }
        String folio = evaluacion.getFolioSolicitud();
        EvaluacionTecnicaDTO guardada = EvaluacionTecnicaMapper.aDTO(folio,
                almacen.registrarEvaluacion(folio, EvaluacionTecnicaMapper.aEntidad(evaluacion)));
        guardada.setAccesorios(evaluacion.getAccesorios());
        return guardada;
    }

    @Override
    public boolean descartarEvaluacion(String folio) {
        return almacen.eliminarEvaluacion(folio);
    }
}
