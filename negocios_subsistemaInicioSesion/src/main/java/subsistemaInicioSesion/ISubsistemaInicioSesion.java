package subsistemaInicioSesion;

import objetosdto.UsuarioDTO;

public interface ISubsistemaInicioSesion {

    UsuarioDTO autenticarUsuario(String correo, String contrasenia);
}
