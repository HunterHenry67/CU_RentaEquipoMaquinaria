package subsistemaInicioSesion;

import objetosdto.UsuarioDTO;

class AutenticadorUsuario {

    UsuarioDTO validarCredenciales(String correo, String contrasenia) {
        if (correo == null || correo.isBlank() || contrasenia == null || contrasenia.isBlank()) {
            return null;
        }
        UsuarioDTO autenticado = new UsuarioDTO();
        autenticado.setCorreo(correo.trim());
        return autenticado;
    }
}
