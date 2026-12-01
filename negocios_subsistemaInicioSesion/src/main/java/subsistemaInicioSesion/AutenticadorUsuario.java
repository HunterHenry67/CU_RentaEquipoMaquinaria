package subsistemaInicioSesion;

import DTO_negocio.UsuarioDTO;

class AutenticadorUsuario {

    // El usuario que inició sesión (el inicio de sesión es simulado: entra cualquier cuenta con correo y contraseña)
    private UsuarioDTO usuario;

    UsuarioDTO autenticar(String correo, String contrasenia) {
        if (correo == null || correo.isBlank() || contrasenia == null || contrasenia.isBlank()) {
            return null;
        }
        usuario = new UsuarioDTO();
        usuario.setCorreo(correo.trim());
        return usuario;
    }
}
