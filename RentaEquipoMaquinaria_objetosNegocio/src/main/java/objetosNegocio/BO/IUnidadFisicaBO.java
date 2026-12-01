/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package objetosNegocio.BO;

import java.util.List;
import DTO_negocio.UnidadFisicaDTO;

/**
 *
 * @author BALAMRUSH
 */
public interface IUnidadFisicaBO {
    
    public abstract List<UnidadFisicaDTO> obtenerUnidadesDeEquipo(Long idEquipo);

    public abstract UnidadFisicaDTO buscarPorId(Long idUnidad);

    public abstract void actualizar(UnidadFisicaDTO unidad);
}
