package at;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UsuarioTest {

    @Test
    void testUsuarioPadrao() {
        Usuario usuario = GeradorDeUsuarios.criarUsuarioPadrao();
        Assertions.assertEquals("Usuário Teste", usuario.getNome());
        Assertions.assertEquals("teste@email.com", usuario.getEmail());
    }

    @Test
    void testUsuarioComNomeCustomizado() {
        Usuario usuario = GeradorDeUsuarios.criarUsuarioComNome("Paloma");
        Assertions.assertEquals("Paloma", usuario.getNome());
        Assertions.assertEquals("custom@email.com", usuario.getEmail());
    }
}
