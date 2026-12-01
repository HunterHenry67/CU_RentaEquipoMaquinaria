/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.EvaluacionTecnicaDTO;

public interface IEvaluacionTecnicaBO {

    EvaluacionTecnicaDTO registrarEvaluacion(EvaluacionTecnicaDTO evaluacion);

    boolean descartarEvaluacion(String folio);
}
