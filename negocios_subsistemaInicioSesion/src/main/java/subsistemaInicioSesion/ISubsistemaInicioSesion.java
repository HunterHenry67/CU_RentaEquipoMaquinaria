package subsistemaInicioSesion;

import DTO_negocio.UsuarioDTO;

public interface ISubsistemaInicioSesion {

    UsuarioDTO autenticarUsuario(String correo, String contrasenia);
}
