package test;

import main.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    @Test
    void deveAutorizarAcessoComRegraAtendida() {
        Usuario usuario = new Usuario();
        usuario.setAtivo(true);
        usuario.setAdmin(true);

        assertTrue(usuario.solicitarAcesso());
    }

    @Test
    void deveNegarAcessoComRegraNaoAtendida() {
        Usuario usuario = new Usuario();
        usuario.setAtivo(true);
        usuario.setAdmin(false);

        assertFalse(usuario.solicitarAcesso());
    }
}