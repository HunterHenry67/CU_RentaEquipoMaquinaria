/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.ContratacionRentaDTO;
import dominio.ContratacionRentaEntidad;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import objetosNegocio.mappers.ContratacionRentaMapper;

public class ContratacionRentaBO implements IContratacionRentaBO {

    private static final String FORMALIZADA = "FORMALIZADA";
    private final IAlmacenTemporal almacen;

    public ContratacionRentaBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public ContratacionRentaDTO registrarContratacion(ContratacionRentaDTO contratacion) {
        if (contratacion == null) {
            return null;
        }
        return ContratacionRentaMapper.aDTO(almacen.registrarContratacion(ContratacionRentaMapper.aEntidad(null, contratacion)));
    }

    @Override
    public boolean cancelarContratacion(Long idContratacion) {
        return almacen.eliminarContratacion(idContratacion);
    }

    @Override
    public List<ContratacionRentaDTO> buscarRentasActivas(String folio, String nombre) {
        List<ContratacionRentaDTO> activas = new ArrayList<>();
        for (ContratacionRentaEntidad contratacion : almacen.consultarContrataciones()) {
            String cliente = contratacion.getCliente() == null ? null : contratacion.getCliente().getNombre();
            if (FORMALIZADA.equals(contratacion.getEstado()) && coincide(contratacion.getFolioSolicitud(), folio)
                    && coincide(cliente, nombre)) {
                activas.add(ContratacionRentaMapper.aDTO(contratacion));
            }
        }
        return activas;
    }

    @Override
    public ContratacionRentaDTO obtenerPorFolio(String folio) {
        if (folio == null || folio.isBlank()) {
            return null;
        }
        for (ContratacionRentaEntidad contratacion : almacen.consultarContrataciones()) {
            if (folio.trim().equalsIgnoreCase(contratacion.getFolioSolicitud())) {
                return ContratacionRentaMapper.aDTO(contratacion);
            }
        }
        return null;
    }

    @Override
    public boolean actualizarEstado(Long idContratacion, String estado) {
        return almacen.actualizarEstadoContratacion(idContratacion, estado);
    }

    private boolean coincide(String valor, String filtro) {
        if (filtro == null || filtro.isBlank()) {
            return true;
        }
        return valor != null && normalizar(valor).contains(normalizar(filtro));
    }

    private String normalizar(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase().trim();
    }
}
