package subsistemaInicioSesion;

import objetosdto.UsuarioDTO;

public class SubsistemaInicioSesion implements ISubsistemaInicioSesion {

    private final AutenticadorUsuario autenticador = new AutenticadorUsuario();

    @Override
    public UsuarioDTO autenticarUsuario(String correo, String contrasenia) {
        return autenticador.validarCredenciales(correo, contrasenia);
    }
}
