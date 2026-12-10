/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.MantenimientoPreventivoDTO;
import dominio.MantenimientoPreventivoEntidad;
import java.time.LocalDate;
import java.util.List;
import objetosNegocio.mappers.MantenimientoPreventivoMapper;

/**
 *
 * @author alexg
 */
public class MantenimientoPreventivoBO implements IMantenimientoPreventivoBO {

    private final IAlmacenTemporal almacen;

    public MantenimientoPreventivoBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public List<MantenimientoPreventivoDTO> consultarMantenimientos(
            Long idUnidad) {

        return MantenimientoPreventivoMapper.aDTOLista(almacen.consultarMantenimientos(idUnidad));
    }

    @Override
    public MantenimientoPreventivoDTO consultarMantenimientoAnterior(Long idUnidad) {

        MantenimientoPreventivoEntidad anterior = null;

        for (MantenimientoPreventivoEntidad mantenimiento : almacen.consultarMantenimientos(idUnidad)) {

            if ("Finalizado".equals(mantenimiento.getEstado()) && mantenimiento.getFechaFin() != null && !mantenimiento.getFechaFin().isAfter(LocalDate.now())) {

                if (anterior == null || mantenimiento.getFechaFin().isAfter(anterior.getFechaFin())) {

                    anterior = mantenimiento;
                }
            }
        }

        return MantenimientoPreventivoMapper.aDTO(anterior);
    }

    @Override
    public boolean registrarMantenimiento(MantenimientoPreventivoDTO mantenimiento) {

        if (mantenimiento == null) {
            return false;
        }

        MantenimientoPreventivoEntidad entidad = MantenimientoPreventivoMapper.aEntidad(mantenimiento);

        return almacen.guardarMantenimiento(entidad);
    }
}
